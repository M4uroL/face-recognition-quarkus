# Quarkus Face Detection API 🚀

Este é um projeto de exemplo que demonstra como utilizar **Machine Learning** em ambiente Java utilizando o framework **Quarkus** e a biblioteca **DJL (Deep Java Library)**.

## 🧠 Sobre o Projeto
O projeto expõe um endpoint REST que recebe uma imagem, processa-a utilizando um modelo pré-treinado de **RetinaFace** via PyTorch e retorna as coordenadas e a confiança dos rostos detectados.

## 🛠 Tecnologias
- **Java 17**
- **Quarkus** (Framework base)
- **DJL (Deep Java Library)** (Abstração para ML)
- **PyTorch Engine** (Motor de inferência)

## 🚀 Como Executar

### Pré-requisitos
- Maven instalado
- JDK 17+

### Iniciando o Servidor
```bash
./mvnw quarkus:dev
```

### Testando a Detecção
Envie uma imagem JPG ou PNG para o endpoint:
```bash
curl -X POST -F "image=@/caminho/para/sua/foto.jpg" http://localhost:8080/face-det/detect
```

## 📂 Estrutura de Arquivos
- `src/main/java/org/example/FaceDetectionResource.java`: Contém a lógica de carregamento do modelo e inferência.
- `pom.xml`: Configurações do Quarkus e dependências da DJL.

---
Desenvolvido por [M4uroL](https://github.com/M4uroL/)
