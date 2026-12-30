# LiveOps AI

**Assistente inteligente para análise de incidentes em operações de transmissão esportiva ao vivo.**

O LiveOps AI é um protótipo desenvolvido em Java e Spring Boot, integrado à API Gemini, com o objetivo de apoiar equipes técnicas na análise e investigação de incidentes durante transmissões esportivas ao vivo.

A aplicação recebe alertas operacionais, interpreta as informações disponíveis e gera uma análise estruturada com possíveis causas, prioridade sugerida e verificações técnicas.

O projeto explora a aplicação de Inteligência Artificial, engenharia de prompts e análise contextual para tornar a investigação de problemas técnicos mais organizada e eficiente.

---

## Objetivo do projeto

Em operações de transmissão ao vivo, problemas técnicos podem comprometer a qualidade da experiência dos espectadores.

O LiveOps AI busca auxiliar os profissionais de TI a organizar as informações de um incidente, identificar possíveis pontos de atenção e priorizar verificações técnicas.

A ferramenta funciona como um apoio à tomada de decisão, mantendo a validação humana como parte fundamental do processo.

## Funcionalidades

- Recebimento e análise de alertas técnicos.
- Identificação de hipóteses para possíveis causas de incidentes.
- Interpretação de métricas operacionais, como latência, bitrate e perda de pacotes.
- Sugestão de prioridade e justificativa para os incidentes.
- Recomendação de verificações técnicas.
- Identificação de informações e métricas que ainda precisam ser coletadas.
- Apresentação estruturada dos resultados em português.

## Tecnologias utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java | Linguagem principal |
| Spring Boot | Estrutura da aplicação e disponibilização dos serviços |
| Maven | Gerenciamento de dependências e execução |
| Gemini API | Processamento e análise inteligente dos alertas |
| HTML | Interface web |

## Como funciona

O funcionamento do LiveOps AI pode ser dividido em quatro etapas:

1. **Recebimento:** o usuário insere um alerta técnico na interface.
2. **Processamento:** a aplicação Java recebe os dados e prepara a solicitação para a API Gemini.
3. **Análise:** a inteligência artificial interpreta o contexto e organiza as informações recebidas.
4. **Resultado:** a aplicação apresenta uma análise estruturada para apoiar a investigação do incidente.

## Estrutura da resposta

As análises geradas seguem uma estrutura padronizada:

- **Resumo:** descrição objetiva do incidente.
- **Hipóteses:** possíveis causas, organizadas por probabilidade.
- **Prioridade sugerida:** classificação e justificativa.
- **Verificações recomendadas:** pontos que devem ser investigados pela equipe técnica.
- **Informações que faltam:** dados necessários para aprofundar a análise.
- **Nível de confiança:** avaliação da confiabilidade da análise e sua justificativa.

## Regras de segurança

O projeto foi desenvolvido com algumas diretrizes para evitar conclusões indevidas:

- Não afirmar uma causa sem evidências suficientes.
- Não inventar métricas ou informações ausentes.
- Apresentar possibilidades como hipóteses.
- Não executar ações automáticas na infraestrutura de transmissão.
- Manter a validação das recomendações sob responsabilidade de profissionais de TI.

## Como executar o projeto

### Pré-requisitos

- Java 21 ou superior.
- Git.
- Acesso à API Gemini e uma chave de API.

### 1. Clonar o repositório

```bash
git clone https://github.com/ojoaopedros/liveops-ai.git
```

### 2. Entrar na pasta do projeto

```bash
cd liveops-ai
```

### 3. Configurar a chave da API Gemini

No PowerShell, configure a variável de ambiente:

```powershell
$env:GEMINI_API_KEY = Read-Host "Cole sua chave da API Gemini"
```

A chave deve ser mantida em uma variável de ambiente, nunca diretamente no código-fonte ou no repositório.

### 4. Executar a aplicação

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### 5. Acessar a interface

Com a aplicação iniciada, acesse:

```text
http://localhost:8080
```

## Executar os testes

Para executar os testes automatizados:

```powershell
.\mvnw.cmd test
```

## Cenários de validação

O protótipo foi exercitado com cenários simulados de incidentes, incluindo:

- Instabilidade na transmissão.
- Redução da qualidade de imagem.
- Falhas de áudio.
- Oscilações no sinal de origem.
- Múltiplos alertas simultâneos.
- Incidentes com métricas de latência, bitrate, perda de pacotes e utilização de recursos.

Esses cenários permitem avaliar a interpretação contextual, a organização das hipóteses e a consistência das recomendações geradas.

## Sobre o projeto

O LiveOps AI é um projeto de estudo e portfólio, desenvolvido para explorar a integração entre desenvolvimento de software e Inteligência Artificial em um contexto de operações tecnológicas.

**Status:** Protótipo funcional, sujeito a melhorias e evoluções.

As análises são experimentais e devem ser validadas por profissionais qualificados. O projeto não está integrado a uma infraestrutura real de transmissão esportiva.

---

**Desenvolvido por João Pedro Souza**

[GitHub](https://github.com/ojoaopedros)
