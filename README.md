Desafio Itau API

API REST para gerenciar transações financeiras e calcular estatísticas (count, sum, avg, min, max) em memória.

Endpoints
Criar transação
{
  "valor": 123.45,
  "dataHora": "2025-09-21T23:00:00Z"
}
retorna a transação salva

GET /operations/statistics
retorna:
{
  "count": 1,
  "sum": 123.45,
  "avg": 123.45,
  "min": 123.45,
  "max": 123.45
}


DELETE /operations/delete
retorna  uma lista vazia [].


Projeto básico sem implemantações de testes e as demais funcionalidades, por enquanto...
