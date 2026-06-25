# Me Desculpa? 

Esse é um projeto full-stack que eu fiz meio de brincadeira e meio pra aprender de verdade. A ideia é simples: é um site de pedido de desculpas. A pessoa escolhe o "nível da burrada" num slider, e dependendo do nível aparecem umas sugestões de "compensação" (presentinhos) que cabem num saldo. No final o pedido fica registrado num painel que só eu acesso.

Começou como um presente, mas no caminho virou um laboratório pra eu treinar back-end, front-end, integração entre os dois e, principalmente, segurança. Aprendi bastante coisa fazendo ele.

## O que eu usei

No back-end:
- Java 25
- Spring Boot 4
- Maven

No front-end:
- HTML, CSS e JavaScript na unha (sem framework)
- Fetch API pra conversar com o back

## O que o projeto faz

No site (a parte que a pessoa usa):
- Tem um slider pra escolher o nível da burrada, e cada nível tem uma mensagem diferente
- As sugestões de presente mudam conforme o nível, e tudo respeita um saldo
- Coloquei uns cards, transições suaves e uma barrinha de saldo pra ficar bonito
- As mensagens de erro aparecem dentro do site mesmo, não naqueles pop-up feios do navegador

No painel de admin (a parte que só eu vejo):
- Tem uma tela de login com chave secreta
- Mostra a lista de pedidos com data e hora
- Mostra um resumo de quantos pedidos e quanto foi gasto
- Tem um botão de resetar o saldo, com uma caixa de confirmação e um aviso

## A parte de segurança (que eu mais curti aprender)

Eu tentei pensar em segurança no projeto inteiro, não só jogar código:
- O back-end nunca confia só no front. Toda compra é validada no servidor (preço negativo, valor absurdo, saldo insuficiente)
- Os endpoints mais sensíveis (ver pedidos e resetar) só funcionam com uma chave secreta
- Usei os verbos HTTP certos: GET pra ler, POST pra modificar. Assim uma ação importante não dispara sem querer
- Configurei o CORS pra aceitar só a origem certa
- A chave secreta não fica no código. Ela é lida de uma variável de ambiente, então não vai pro GitHub
- Configurei pra não vazar detalhe interno nos erros (sem stack trace, sem mensagem técnica pro usuário)

## Os endpoints da API

| Método | Rota | O que faz | Precisa de chave |
|--------|------|-----------|------------------|
| GET | `/saldo` | Devolve o saldo atual | Não |
| POST | `/comprar` | Registra uma compra (com validação) | Não |
| GET | `/compras` | Lista os pedidos | Sim  |
| POST | `/resetar` | Zera o saldo e limpa as compras | Sim  |

## Como rodar

O back-end:
```bash
cd backend
./mvnw spring-boot:run
```
Aí ele sobe em `http://localhost:8080`.

A chave secreta vem da variável de ambiente `CHAVE_SECRETA`. Se eu não definir nenhuma, ele usa uma padrão de desenvolvimento (`chave-local-dev`).

O front-end:
- É só abrir os arquivos da pasta `frontend` com um servidor local (eu uso a extensão Live Server do VS Code)

## Como tá organizado

```
me-desculpa/
 backend/    (a API em Java + Spring Boot)
  frontend/   (o site e o painel)
```

---

Feito por mim, [kayky-coder](https://github.com/kayky-coder) 
