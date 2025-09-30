# Parkin App

Aplicativo Android para gerenciamento de estacionamentos, desenvolvido em Kotlin.

## Descrição Detalhada
O Parkin App tem como objetivo facilitar o controle de vagas em estacionamentos, permitindo que usuários consultem vagas disponíveis, registrem a entrada e saída de veículos e realizem cadastro e autenticação. Todas as operações são integradas a uma API remota, garantindo que os dados estejam sempre atualizados.

### Funcionalidades detalhadas
- **Consulta de vagas disponíveis:** Permite ao usuário visualizar em tempo real as vagas livres no estacionamento, consumindo dados diretamente da API.
- **Cadastro e autenticação de usuários:** Usuários podem criar contas e fazer login para acessar as funcionalidades do app.
- **Registro de entrada e saída de veículos:** Usuários podem registrar a entrada e saída de veículos, atualizando o status das vagas no sistema.
- **Integração com API remota:** Todas as operações são realizadas via requisições HTTP para um backend, garantindo sincronização dos dados.

### Limitações e status atual
- O projeto não está funcionando corretamente, pois o tempo efetivo de desenvolvimento foi de apenas dois dias.
- Algumas funcionalidades podem estar incompletas ou apresentar falhas.
- A funcionalidade de histórico de movimentações (visualização do histórico de entradas e saídas de veículos) não foi implementada devido ao tempo reduzido.

## Funcionalidades
- Consulta de vagas disponíveis
- Cadastro e autenticação de usuários
- Registro de entrada e saída de veículos
- Integração com API remota

## Estrutura do Projeto
```
app/
 ├── src/
 │   ├── main/
 │   │   ├── java/br/com/mendo/parkin_app/
 │   │   │   ├── data/remote/api/   # Serviços de API (Retrofit)
 │   │   │   ├── di/                # Injeção de dependências (Hilt)
 │   │   │   └── ...                # Outras camadas (ViewModel, Repository, etc)
 │   │   ├── res/                   # Recursos (layouts, drawables, etc)
 │   │   └── AndroidManifest.xml
 │   └── test/                      # Testes unitários
 └── build.gradle.kts               # Configuração do módulo app
```

## Tecnologias e Dependências
- **Kotlin**
- **Android SDK**
- **Dagger Hilt** (injeção de dependências)
- **Retrofit** (HTTP client)
- **Gson** (serialização JSON)
- **JUnit** (testes)

## Configuração e Execução
1. **Pré-requisitos:**
   - Android Studio (recomendado)
   - JDK 17+
   - Emulador ou dispositivo Android

2. **Clonando o repositório:**
   ```sh
   git clone <url-do-repositorio>
   cd parkin
   ```

3. **Configurando variáveis locais:**
   - Edite `local.properties` para definir o caminho do SDK Android, se necessário.

4. **Build e execução:**
   - Abra o projeto no Android Studio.
   - Sincronize o Gradle.
   - Execute o app em um emulador ou dispositivo.

## Contribuição
1. Fork este repositório
2. Crie uma branch (`git checkout -b feature/nome-da-feature`)
3. Commit suas alterações (`git commit -am 'feat: nova feature'`)
4. Push para o branch (`git push origin feature/nome-da-feature`)
5. Abra um Pull Request

## Contato
Dúvidas ou sugestões? Entre em contato.

---

> Projeto desenvolvido para fins de estudo e demonstração.
> 
