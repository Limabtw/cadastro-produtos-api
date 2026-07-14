# API REST de Cadastro de Produtos

Projeto desenvolvido como atividade da EBAC utilizando **Spring Boot** para criar uma API REST simples de gerenciamento de produtos.

##  Funcionalidades

A API permite:

- Consultar todos os produtos
- Consultar um produto por ID
- Adicionar um novo produto
- Atualizar um produto existente
- Remover um produto

Os dados são armazenados em memória, sem utilização de banco de dados.

##  Tecnologias utilizadas

- Java
- Spring Boot
- Maven
- Spring Web
##  Endpoints

### Listar produtos

```
GET /produtos
```

### Buscar produto por ID

```
GET /produtos/{id}
```

### Adicionar produto

```
POST /produtos
```

Exemplo de JSON:

```json
{
  "id": 4,
  "nome": "Monitor",
  "preco": 1500.00
}
```

### Atualizar produto

```
PATCH /produtos/{id}
```

Exemplo de JSON:

```json
{
  "nome": "Monitor Gamer",
  "preco": 1800.00
}
```

### Remover produto

```
DELETE /produtos/{id}
```

##  Autor

Projeto desenvolvido por **Gustavo Lima** como atividade prática da **EBAC**.