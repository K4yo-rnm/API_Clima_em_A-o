# Clima em Ação
Projeto que visa estudar Spring Boot. uma aplicação que consome a [Weather API](https://www.weatherapi.com/), API também gratuita para de previsão do tempo que engloba o Brasil.

## Tecnologias Utilizadas
A tecnologia, e dependências instaladas para criação do projeto:
* Spring Boot 4.2.0
* Java 25
* HTML CSS
* Srping Web

## Estrutura do Projeto
```text
previsao-tempo/
|─ src/
│  └── main/
│      ├── java/com/caio/previsao_tempo
│      │      ├── config/
│      │      │     └─ WeatherApiConfig.java
│      │      │                  
│      │      ├── controller/
│      │      │     ├─ ClimaController.java
│      │      │     └─ HomeController.java
│      │      │                  
│      │      ├── dto/
│      │      │     └─ ClimaResponse.java
│      │      │
│      │      └── service/         
│      │            └─ ClimaService.java
│      │      
│      │      
│      └── resources/     
│             ├─ statis/
│             │     └─ style.css
│             │
│             ├─ templates/
│             │     └─ index.html
│             │
│             └─ application.properties
│
├── .gitignore
├── HEPL.md
├── pom.xml
└── README.md
```

`config/WeatherApiConfig.java`: Reponsável pela conexão com a API Weather;

`service/ClimaService.java`: Consulta o clima com JsonNode;

`controller/HomeController.java`: Utiliza e manda para o `ClimaResponde` os dados obtidos de `ClimaService` para retorna no index.html;

`controller/ClimaController.java`: Versão antiga urilizando resposta como JSON, usado para teste;

`dto/ClimaResponse.java`: Recebe os valores que `ClimaService` manda;

