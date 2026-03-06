# 🔍 Extrator de Acessibilidade Web (Java)

Este é um projeto desenvolvido em Java para realizar auditorias automáticas de acessibilidade em arquivos HTML. O foco inicial é identificar imagens que não possuem o atributo `alt`, garantindo que pessoas com deficiência visual possam compreender o conteúdo através de leitores de tela.

> **Propósito:** Tecnologia a serviço da inclusão digital.

## 🛠️ Funcionalidades
- Leitura automatizada de arquivos HTML.
- Identificação de tags `<img>` sem descrição de acessibilidade.
- Relatório detalhado com número da linha e trecho do código com falha.

## 🚀 Como Executar
1. Certifique-se de ter o Java JDK 17+ instalado.
2. Clone este repositório.
3. Coloque o arquivo HTML que deseja analisar na pasta `docs/teste.html`.
4. Execute a classe `Main.java` através da sua IDE preferida.

## 📂 Estrutura do Projeto
- `src/main/java/br/com/aysla/acessibilidade`: Código fonte em Java.
- `docs/`: Arquivos HTML usados para os testes de auditoria.

## 📈 Evoluções Planejadas
- [ ] Implementar a biblioteca **Jsoup** para análises mais complexas.
- [ ] Exportar o relatório final em formato PDF ou JSON.
- [ ] Verificar outras tags de acessibilidade (como `aria-label`).

---
Desenvolvido por [Aysla Nascimento](https://www.linkedin.com/in/aysla-nascimento)