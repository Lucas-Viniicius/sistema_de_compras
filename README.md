# 🛍️ Sistema de Compras em Java  

## 📖 Descrição  
Este projeto é um **mini sistema de compras** desenvolvido em **Java**, com foco em praticar os conceitos de **Programação Orientada a Objetos (POO)** e o uso da classe **ArrayList**.  

O programa simula uma **loja virtual simples**, onde o usuário recebe um **cartão de crédito com limite definido** e pode realizar **compras de produtos**, acompanhando o valor total gasto e o limite restante do cartão.  

---

## ⚙️ Funcionalidades  

- 💳 **Criação de cartão de crédito** com limite definido pelo usuário.  
- 🛒 **Cadastro de produtos** com nome e preço.  
- ✅ **Confirmação de compras** e verificação automática do limite disponível.  
- ❌ **Bloqueio de compras** quando o limite é insuficiente.  
- 📋 **Listagem de todos os produtos comprados**.  
- 💰 **Cálculo automático da fatura total**.  
- ✨ **Formatação de valores monetários (R$)** com duas casas decimais.  
- 📂 Utilização de **ArrayList** para armazenar os produtos comprados.  

---

## 🧱 Conceitos de POO aplicados  

- **Encapsulamento:** uso de getters e setters para proteger os atributos das classes.  
- **Composição de classes:** o cartão de crédito contém uma lista de objetos Produtos.  
- **Organização em pacotes:** separação das classes em sistemaCompras e MainLoja. 
- **Controle de fluxo e lógica de negócios:** O método "comprar()" realiza a verificação de limite antes de efetuar a compra. 
- **Ordenação de ArrayList:** Ordena a lista de compras por através dos valores dos produtos.
- **Reuso e modularidade:** métodos auxiliares (limparTela, pularLinha) e estrutura limpa no main.  

---

## 📝 Obs: ##
- (Fiz um commit direto, pois consegui desenvolver ele de forma rápida) -> Esse simples projeto foi criado apenas para praticar e concluir meu curso de ArrayList + POO da Alura. Futuramente eu voltarei nele e irei adicionar uma interface gráfica, novos métodos e até integração com Spring Boot. 🚀