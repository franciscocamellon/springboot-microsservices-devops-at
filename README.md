# GeoFrete (assessment de microsserviços)

Projeto pequeno com **3 microsserviços Spring Boot** que se comunicam por HTTP e **1 serviço de banco** (PostgreSQL) rodando no **Minikube (Kubernetes local)**.

## Visão geral

- **location-service**: disponibiliza a distância (km) entre um “depósito” fixo e o destino informado.
- **pricing-service**: disponibiliza o cálculo de preço com base em distância (km) e peso (kg).
- **quote-service**: serviço voltado ao usuário; **consome** os dois serviços acima, **persiste** a cotação e retorna a resposta.
- **postgres**: banco de dados da aplicação (persistência das cotações).

Comunicação dentro do cluster:
- `quote-service -> location-service` via `http://location-service:8080/distance`
- `quote-service -> pricing-service` via `http://pricing-service:8080/price`

## Por que Minikube (e não um cluster Kubernetes gerenciado)?
Para um assessment acadêmico, **Minikube** é a melhor escolha porque roda Kubernetes localmente (sem custos, sem credenciais de cloud), e qualquer avaliador consegue reproduzir o ambiente no próprio computador.

## Endpoints

### location-service
- `GET /distance?destLat={lat}&destLon={lon}`
  - Resposta: `{ "distanceKm": 12.34 }`

### pricing-service
- `GET /price?distanceKm={km}&weightKg={kg}`
  - Resposta: `{ "total": 27.90, "currency": "BRL" }`

### quote-service
- `POST /quotes`
  - Body:
    ```json
    { "destLat": -15.80, "destLon": -47.88, "weightKg": 3.2 }
    ```
  - Resposta (exemplo):
    ```json
    {
      "quoteId": "b7f52c5b-2ca9-4abc-9d57-9c78f6b8e253",
      "distanceKm": 1.23,
      "total": 19.90,
      "currency": "BRL",
      "createdAt": "2025-12-01T12:00:00Z"
    }
    ```

- `GET /quotes/{id}`

## Requisitos / Pré-requisitos
- Java 21+
- Docker
- kubectl
- Minikube
- (Opcional) Maven instalado. Os Dockerfiles já fazem `mvn package -DskipTests` dentro da imagem.

## Como rodar os testes e gerar cobertura (>80%)
Os serviços usam **JaCoCo** com regra para falhar o build se a cobertura ficar abaixo de **80%**.

Em cada serviço, execute:
```bash
mvn -q clean verify
```

Relatório HTML (por serviço):
- `target/site/jacoco/index.html`

## Subindo no Minikube (Kubernetes local)

### 1) Iniciar o Minikube
```bash
minikube start
```

### 2) Usar o Docker do Minikube (para imagens locais)
No PowerShell:
```powershell
& minikube -p minikube docker-env --shell powershell | Invoke-Expression
```
No Bash:
```bash
eval $(minikube -p minikube docker-env)
```

### 3) Build das imagens
Na raiz do repositório:
```bash
docker build -t geofrete/location-service:latest ./location-service
docker build -t geofrete/pricing-service:latest ./pricing-service
docker build -t geofrete/quote-service:latest ./quote-service
```

### 4) Deploy no cluster
```bash
kubectl apply -f k8s/
```

Verifique os pods:
```bash
kubectl get pods -n geofrete
```

### 5) Acessar o quote-service
Opção A (recomendado): port-forward
```bash
kubectl -n geofrete port-forward svc/quote-service 8080:8080
```

Agora teste:
```bash
curl -X POST http://localhost:8080/quotes \
  -H "Content-Type: application/json" \
  -d '{"destLat":-15.80,"destLon":-47.88,"weightKg":3.2}'
```

Opção B: NodePort via Minikube
```bash
minikube service -n geofrete quote-service
```

### 6) Limpar tudo
```bash
kubectl delete -f k8s/
```

## Organização do repositório no GitHub (processo sugerido)
1. Crie um repositório no GitHub (ex.: `geofrete-microservices`).
2. Faça commit inicial com esta estrutura:
   - `location-service/`
   - `pricing-service/`
   - `quote-service/`
   - `k8s/`
   - `README.md`
3. Use a branch `main` como padrão.
4. Faça commits pequenos e com mensagens claras (ex.: `feat: quote-service endpoint POST /quotes`).
5. (Opcional) Adicione GitHub Actions para rodar `mvn verify` em todos os serviços ao fazer push/PR.
   Há um exemplo em `.github/workflows/ci.yml`.

## Observações
- O Postgres está configurado com credenciais simples via Secret (apenas para fins acadêmicos).
- A persistência de schema está via `hibernate.ddl-auto=update` no quote-service (adequado para protótipo).

