<p align="center">
<img src="https://www.semace.ce.gov.br/wp-content/uploads/sites/46/2023/03/Secretaria-do-Meio-Ambiente-e-Mudanca-do-Clima-final-1.svg" alt="Secretaria do Meio Ambiente e Mudança do Clima" width="100%" style="max-width: 420px;">

</p>

# GeoSemace API
## Descrição

O **[GeoSemace-Backend-API](https://gitlab-gcp.semace.ce.gov.br/semace/geosemace-backend-api)** é o núcleo da aplicação responsável por disponibilizar, de forma segura e escalável, os dados e serviços que alimentam o sistema **GeoSemace**.

O projeto nasce da evolução da ferramenta **GEO Maps**, trazendo uma arquitetura mais robusta e moderna, com o objetivo de integrar e disponibilizar informações geoespaciais relevantes, tanto de fontes **internas** quanto **externas**.

Com isso, o sistema possibilita:
- Maior confiabilidade no fornecimento de dados georreferenciados.
- Novos recursos que aprimoram a análise de dados ambientais e imobiliários.
- Melhor eficiência no cruzamento de informações entre diferentes sistemas e bancos de dados.
- Suporte à tomada de decisão das partes interessadas, por meio de dados centralizados e consistentes.

A API segue os princípios de **REST**, utilizando **Java + Spring Boot** e integração com **PostgreSQL/PostGIS**, garantindo alta performance para consultas espaciais e integração com o frontend (GeoSemace Maps).
## Tecnologias
* Docker
* Java 21
* Jococo
* JUnit
* JWT for REST API
* Maven
* Model Mapper
* Mokito
* PostgreSQL
* Swagger
* Surfire
* Scheduling Tasks
* Spring Boot
* Spring Statemachine
* Testes Unitários e de Integração

## Diagrama de Classes

```mermaid
classDiagram

%% ===================== CONTROLLERS =====================
class APIController {
  +String getStatus()
  +AuthorizationDTO getAuthorization()
}

class CamadaController {
  +CamadaDTO find()
  +List~CamadaDTO~ findAll()
  +String save()
  +String delete()
  +CamadaDTO update()
  +List~CamadaDTO~ findKeys()
  +List~CamadaDTO~ findFiltro()
  +CamadaDTO findUTM()
}

class DicionarioController {
  +List~TiposDTO~ getTipos()
  +List~FontesDTO~ getFontes()
}

%% ===================== SERVICES =====================
class ApiService {
  +AuthorizationDTO getAuthorization()
}

class CamadaService {
  +CamadaDTO find()
  +List~CamadaDTO~ findAll()
  +String save()
  +String delete()
  +CamadaDTO update()
  +List~CamadaDTO~ findKeys()
  +List~CamadaDTO~ findFiltro()
  +CamadaDTO findUTM()
}

class DicionarioService {
  +List~TiposDTO~ getTipos()
  +List~FontesDTO~ getFontes()
}

%% ===================== SERVICE IMPLEMENTATIONS =====================
class ApiServiceImpl
class CamadaServiceImpl
class DicionarioServiceImpl
class KeycloakRoleExtractorProvider {
  +AuthorizationDTO getAuthorization()
}

%% ===================== PROVIDERS =====================
class DicionarioProvider {
  +List~Tipo~ getTipos()
  +List~Fonte~ getFontes()
}

%% ===================== DTOs =====================
class AuthorizationDTO {
  +String username
  +String name
  +String email
  +String token
  +List roles
}

class FiltroCamadaDTO {
  +String fiscalizacao
  +String licenciamento
  +String baseCartografica
}

class CamadaDTO {
  +Integer id
  +String titulo
  +String tipo
  +String fonte
  +String descricao
  +String projecaoCartografica
  +String nivelAcesso
  +byte[] arquivo
  +Date dataCadastro
  +String coordenadasUtm
}

class FonteDTO {
  +id
  +descricao
}

class TipoDTO {
  +id
  +descricao
}

%% ===================== ENTITIES =====================
class Camada {
  +Integer id
  +String titulo
  +Tipo tipo
  +Fonte fonte
  +String descricao
  +String projecaoCartografica
  +NivelAcesso nivelAcesso
  +byte[] arquivo
  +Date dataCadastro
  +String coordenadasUtm
}

class Fonte {
  +id
  +descricao
}

class Tipo {
  +id
  +descricao
}

class NivelAcesso {
  +id
  +descricao
}

%% ===================== RELATIONSHIPS =====================
APIController --> ApiService
ApiService <|.. ApiServiceImpl
ApiServiceImpl --> KeycloakRoleExtractorProvider
ApiServiceImpl --> AuthorizationDTO

CamadaController --> CamadaService
CamadaService <|.. CamadaServiceImpl
CamadaServiceImpl --> CamadaRepository
CamadaServiceImpl --> CamadaDTO
CamadaServiceImpl --> FiltroCamadaDTO
Camada --> Fonte
Camada --> Tipo
Camada --> NivelAcesso

DicionarioController --> DicionarioService
DicionarioService <|.. DicionarioServiceImpl
DicionarioServiceImpl --> DicionarioProvider
DicionarioProvider --> Tipo
DicionarioProvider --> Fonte
DicionarioServiceImpl --> TipoDTO
DicionarioServiceImpl --> FonteDTO
```

### Compile e Package

A API também foi desenvolvida para rodar com um `jar`. Para gerar este `jar`, você deve executar:

```bash
mvn package
```

### Test
Para a fase de teste unitário, você pode executar:

```bash
mvn test
```

### Run


Para executar a API, execute o jar da seguinte maneira:
```bash
java -jar geosemace-backend-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

ou

```bash
mvn spring-boot:run -Dspring.profiles.active=dev
```
Por padrão, a API estará disponível em [http://localhost:8081/api](http://localhost:8081/api)

### Documentação

* Swagger (ambiente de desenvolvimento): [http://localhost:8081/swagger-ui/index.html](http://localhost:8081/swagger-ui/index.html)


## Docker

```bash
$ MAVEN_PROFILE=dev docker compose up -d
```
## Author
- [Cledson Francisco Silva](http://https://cledsonfs.com.br/)
