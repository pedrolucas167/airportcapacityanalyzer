# Airport Capacity Analyzer

API REST em Java/Spring Boot para calcular a lotação máxima de uma sala de espera a partir dos horários de entrada e saída dos passageiros.

## O que foi entregue
- `POST /api/max-simultaneous`
- Validação dos dados de entrada com `jakarta.validation`
- Algoritmo com ordenação + dois ponteiros
- Explicação técnica e explicação para o cliente
- Testes unitários e de integração básicos
- Coleção do Postman para importação

## Como executar
Na raiz do projeto:

```bash
./mvnw test
./mvnw spring-boot:run
```

## Como testar a API

### Endpoint
`POST /api/max-simultaneous`

### Exemplo de body
```json
{
  "n": 3,
  "entries": [1, 5, 7],
  "exits": [9, 13, 12]
}
```

### Resposta esperada
```json
{
  "maxSimultaneous": 3
}
```

## Regras de validação
- `n` deve estar entre 1 e 100
- `entries` e `exits` não podem ser nulas
- `entries` e `exits` devem ter tamanho compatível com `n`
- cada valor deve estar entre 1 e 1000
- se uma entrada acontecer no mesmo instante de uma saída, a saída é considerada primeiro

## Lógica do algoritmo
1. Ordena as listas de entrada e saída.
2. Usa dois ponteiros para percorrer as listas ao mesmo tempo.
3. Quando a próxima entrada acontece antes da próxima saída, soma 1 na ocupação atual.
4. Quando a próxima saída acontece antes ou no mesmo instante, subtrai 1.
5. Guarda o maior valor encontrado durante o percurso.

### Complexidade
- Tempo: `O(n log n)` por causa da ordenação
- Espaço: `O(n)`

## Explicação para o cliente
O sistema compara os horários em que as pessoas entram e saem da sala de espera. Ele conta quantas pessoas ficaram dentro ao mesmo tempo e guarda o maior número encontrado. Assim, é possível saber o pico de lotação da sala e entender se o espaço está dimensionado corretamente.

## Exemplos do enunciado
- `N = 3`, `E = [1,5,7]`, `S = [9,13,12]` → `3`
- `N = 4`, `E = [1,4,8,10]`, `S = [3,8,10,17]` → `1`

## Postman
Importe o arquivo `postman_collection.json` no Postman para testar a API rapidamente.
