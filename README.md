# 🎓 Sistema de Estudantes

API REST desenvolvida com **Spring Boot** para consulta de informações acadêmicas como cursos e estudantes cadastrados.

---

## ⚡ Como Executar

**Pré-requisitos:** Java 17+ e IntelliJ IDEA instalados.

1. Abra o projeto na IntelliJ IDEA
2. Localize o arquivo `SistemaEstudanteApplication.java`
3. Clique no botão ▶️ ao lado do `main` ou pressione **Shift + F10**
4. Acesse `http://localhost:8080` no navegador

---

## 📍 Endpoints Disponíveis

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/sistema/info` | Informações do sistema |
| GET | `/api/cursos` | Lista todos os cursos disponíveis |
| GET | `/api/cursos/{id}` | Busca curso pelo ID |
| GET | `/api/estudantes/{matricula}` | Busca estudante pela matrícula |
| GET | `/api/estudantes/curso/{curso}` | Busca estudantes por curso |

---

## 💡 Exemplos de Uso

**Informações do sistema:**
```
http://localhost:8080/api/sistema/info
```

**Listar todos os cursos:**
```
http://localhost:8080/api/cursos
```

**Buscar curso por ID:**
```
http://localhost:8080/api/cursos/1
http://localhost:8080/api/cursos/2
http://localhost:8080/api/cursos/3
http://localhost:8080/api/cursos/4
http://localhost:8080/api/cursos/5
```

**Buscar estudante por matrícula:**
```
http://localhost:8080/api/estudantes/1
http://localhost:8080/api/estudantes/2
http://localhost:8080/api/estudantes/3
```

**Buscar estudantes por curso:**
```
http://localhost:8080/api/estudantes/curso/ADS
```

---

## 🪶 Autor

**Nome:** Breno Antonioli

**Matrícula:** 20246796