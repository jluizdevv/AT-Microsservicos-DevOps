# Microsserviços com Java 21, Spring Boot e Kubernetes

Este projeto é uma implementação de arquitetura de microsserviços para um E-commerce simplificado. O objetivo é demonstrar a comunicação entre serviços, persistência de dados distribuída e orquestração de containers.

## 🚀 Tecnologias Utilizadas

- **Java 21** (LTS)
- **Spring Boot 3.5.8**
- **Spring Data JPA** (Persistência)
- **Spring Cloud OpenFeign** (Comunicação Síncrona)
- **Docker** (Containerização)
- **Kubernetes / Minikube** (Orquestração)
- **PostgreSQL** (Banco de Dados)

## ARCHITECTURE

O sistema é composto por 3 componentes principais rodando no cluster Kubernetes:

1.  **Product Service (Porta 8080):** Gerencia o catálogo de produtos e persiste dados no PostgreSQL.
2.  **Order Service (Porta 8081):** Realiza pedidos consumindo o Product Service via cliente HTTP (Feign).
3.  **Database (PostgreSQL):** Banco de dados relacional para persistência dos produtos.

Passo 1: Clonar o Repositório
```bash
git clone https://github.com/jluizdevv/AT-Microsservicos-DevOps.git
cd Assessment-Microsservicos

Passo 2: Compilar os Microsserviços
Gere os arquivos .jar das aplicações:
cd product-service
mvn clean package -DskipTests
cd ../order-service
mvn clean package -DskipTests
cd ..

Passo 3: Criar Imagens Docker
Construa as imagens localmente (Certifique-se de que o Docker está rodando):
# Na raiz do projeto
docker build -t zekadev/product-service:v1 ./product-service
docker build -t zekadev/order-service:v1 ./order-service

Passo 4: Carregar Imagens no Minikube
Como as imagens são locais, precisamos enviá-las para dentro do cluster Minikube:
minikube image load zekadev/product-service:v1
minikube image load zekadev/order-service:v1

Passo 5: Deploy no Kubernetes
Aplique os manifestos para criar os Deployments e Services:
kubectl apply -f k8s/deployment.yaml
Verifique se os pods estão rodando (Status: Running):
kubectl get pods

🧪 Como Testar (Endpoints)
Devido ao isolamento do Minikube, recomenda-se usar o port-forward para expor as portas para o localhost.

Teste 1: Listar Produtos (Product Service)
1.Abra um terminal e inicie o túnel:
kubectl port-forward service/product-service 8080:8080
2.Faça a requisição (GET):
# Pode usar o navegador ou curl. No Windows use curl.exe
curl.exe -v "http://localhost:8080/products"
Resposta esperada: Lista de produtos JSON (Notebook, Mouse, etc).
Teste 2: Realizar um Pedido (Order Service)
1.Abra um NOVO terminal e inicie o túnel:
kubectl port-forward service/order-service 8081:8081
2.Faça a requisição (POST) para comprar 2 Notebooks:
# No Windows (PowerShell) use curl.exe
curl.exe -X POST "http://localhost:8081/orders?productId=1&quantity=2"

🗃️ Estrutura do Banco de Dados
O product-service popula automaticamente o banco de dados ao iniciar (DataLoader.java).
Para inspecionar o banco rodando no Kubernetes:
1. Descubra o nome do pod do postgres
kubectl get pods
2. Acesse o container (Substitua pelo nome do seu pod)
kubectl exec -it postgres-deployment-XXXXXX -- psql -U postgres -d productsdb
3. Execute SQL
select * from tb_products;

📝 Autor
Desenvolvido por José Luiz



















