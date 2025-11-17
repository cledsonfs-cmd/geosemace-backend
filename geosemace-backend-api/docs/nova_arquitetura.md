```mermaid
flowchart TB
    %% Camada de Aplicação
    subgraph App["Camada de Aplicação"]
        SPA["Frontend SPA (Browser)"]
        MapTiles["Map Tile Server\n(tiles/geojson)"]
    end

    %% Camada de Gateway
    subgraph Gateway["Camada de Gateway"]
        GW["Spring Cloud Gateway"]
        Keycloak["Keycloak\nOIDC/OAuth2"]
    end

    %% Camada de Serviço
    subgraph Service["Camada de Serviço"]
        GeoAPI["GeoSemace-API.jar\n(Orquestrador / BFF)"]
    end

    %% Camada de Microserviços
    subgraph Microservices["Camada de Microserviços"]
        Natur["NaturPersist-API.jar"]
        Geo["GeoPersiste.jar"]
        Silla["SillaPersist.jar"]
    end

    %% Camada de Persistência
    subgraph Persistence["Camada de Persistência"]
        DBNatur["DB Natur\nmetadados.sql"]
        DBGeo["DB Geo\nmetadados.sql"]
        DBSilla["DB Silla\nmetadados.sql"]
        Storage["Storage Server\ncamadas/..."]
    end

    %% Fluxo principal
    SPA -->|HTTPS| GW
    GW -->|OIDC/Auth| Keycloak
    GW -->|REST/JSON| GeoAPI

    GeoAPI -->|REST/JSON| Natur
    GeoAPI -->|REST/JSON| Geo
    GeoAPI -->|REST/JSON| Silla

    %% Persistência
    Natur -->|JDBC/SSL| DBNatur
    Geo -->|JDBC/SSL| DBGeo
    Silla -->|JDBC/SSL| DBSilla
    Silla -->|HTTPS/S3| Storage

    %% Map Tiles acessado direto
    SPA -->|SDK/tiles| MapTiles
```
