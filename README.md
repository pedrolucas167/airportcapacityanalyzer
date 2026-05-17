# Airport Capacity Analyzer

Solução em Java (Spring Boot) para o desafio de calcular a lotação máxima de uma sala de espera.

## Resumo do que está aqui
- API REST em `SimultaneousController` que recebe um JSON com `n`, `entries` e `exits` e retorna o número máximo de passageiros simultâneos.
- Serviço `WaitingRoomCapacityService` com o algoritmo principal.
- Validações de entrada usando `jakarta.validation` no DTO `PassengerRequest`.

## Como executar
No diretório do projeto:

```bash
./mvnw test     
./mvnw spring-boot:run   
```

## Endpoints
POST /api/max-simultaneous
- Body (JSON):
  {
    "n": 3,
    "entries": [1,5,7],
    "exits": [9,13,12]
  }
- Resposta (200):
  {
    "maxSimultaneous": 3
  }

## Observações de validação
- `n` deve ser entre 1 e 100.
- `entries` e `exits` devem ser listas não-nulas com tamanho entre 1 e 100 e elementos entre 1 e 1000.
- O controller valida que `entries.size() == n` e `exits.size() == n` e retorna 400 caso contrário.

## Algoritmo (explicação técnica)
O problema pede o número máximo de passageiros simultâneos dado o tempo de entrada de cada passageiro (lista E) e o tempo de saída (lista S). A implementação usa a técnica clássica de ordenar as duas listas separadamente e então percorrê-las com dois ponteiros:

1. Ordena `entries` e `exits` em ordem crescente.
2. Usa dois índices `i` (para entries) e `j` (para exits), ambos inicialmente 0, e duas variáveis `current` (número atual de pessoas na sala) e `max` (máximo observado).
3. Enquanto houver elementos em ambas as listas:
   - Se `entries[i] < exits[j]`, significa que há uma nova entrada antes da próxima saída => `current++`, atualiza `max` se necessário, e `i++`.
   - Caso contrário (`entries[i] >= exits[j]`), processa a saída: `current--` e `j++`.

Importante: a regra do enunciado diz que se um passageiro entra no mesmo momento em que outro sai, então naquele instante só é contabilizada uma pessoa. Para respeitar isso, o código considera que quando `entries[i] == exits[j]` a saída é processada antes da entrada (ou seja, a condição de incremento é `entries[i] < exits[j]`). Assim, empates fazem com que não haja um momento em que ambos sejam contados.

Após o laço principal, se ainda restarem entradas sem saídas correspondentes no processamento sequencial, cada uma aumenta `current` e pode aumentar `max`. Se restarem saídas, diminuem `current`.

Complexidade: ordenar ambas as listas domina o custo -> O(n log n). O processamento com dois ponteiros é O(n). Espaço adicional é O(n) para as listas ordenadas (pode-se ordenar in-place para reduzir uso).

## Explicação para o cliente (leiga)
Recebemos dois conjuntos de horários: quando cada pessoa entrou e quando saiu da sala de espera. Ordenamos esses horários e simulamos, ao longo do tempo, quantas pessoas estão dentro da sala. Sempre que alguém entra aumentamos o contador; quando alguém sai diminuímos. Se duas pessoas chegarem e saírem ao mesmo tempo, consideramos que a saída acontece antes da entrada (por exemplo, alguém sai e só depois outra pessoa entra), então não contamos os dois simultaneamente. Com isso, encontramos o maior número de pessoas que estiveram juntas na sala em um mesmo instante.

## Exemplos
- Exemplo 1
  - N = 3, E = [1,5,7], S = [9,13,12] → resposta 3
- Exemplo 2
  - N = 4, E = [1,4,8,10], S = [3,8,10,17] → resposta 1

## Observações finais e melhorias possíveis
- A API já aplica validação básica via `jakarta.validation` e faz uma checagem extra no controller do tamanho das listas.
- Melhorias: adicionar testes unitários para `WaitingRoomCapacityService`, tratar melhor mensagens de erro do `@Valid` (transformar em JSON com campos e mensagens), e adicionar contratos (OpenAPI) para a API.


