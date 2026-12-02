# Clínica Cão Feliz (KAVA)

Sistema de cadastro de pets da Clínica Cão Feliz, em Java puro (sem Maven nem Gradle).

## Requisitos

- JDK 22
- VS Code com a extensão **Extension Pack for Java** (`vscjava.vscode-java-pack`)
- MySQL Server (ou MariaDB) na porta `3306`

## Banco de dados

1. Execute o script `src/model/scheme.sql` para criar o banco `mydb` e as tabelas.
   O script é idempotente: pode ser executado várias vezes sem duplicar o tutor padrão.
2. Se você já executou uma versão antiga do script, rode também `src/model/limpar_duplicados.sql`
   para remover tutores "Tutor Balcão" duplicados.
3. As credenciais ficam em `db.properties` (fora do git). Copie o exemplo:

   ```powershell
   Copy-Item db.properties.example db.properties
   ```

   Ajuste `db.user` e `db.password` se o seu MySQL não usar `root` sem senha.
   Também é possível configurar pelas variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`.

## Executando (recomendado)

```powershell
.\compilar.ps1
.\executar.ps1
```

O `executar.ps1` já inclui o driver MySQL no classpath e configura o console em UTF-8.
Se o PowerShell bloquear a execução de scripts:

```powershell
powershell -ExecutionPolicy Bypass -File .\executar.ps1
```

## Executando no VS Code

Abra esta pasta como workspace. A extensão Java usa `.vscode/settings.json`:

- código-fonte: `src`
- saída compilada: `bin`
- bibliotecas: `src/lib/**/*.jar` (inclui o conector MySQL)

Para rodar, use o botão **Run** ou `F5` com a configuração **Main (Clínica Cão Feliz)**.

## Executando manualmente no terminal

```powershell
javac -encoding UTF-8 -cp "src/lib/mysql-connector-j-8.4.0.jar" -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
java -Dfile.encoding=UTF-8 -cp "bin;src/lib/mysql-connector-j-8.4.0.jar" view.Main
```

> O `-cp` do `java` **precisa** incluir o `.jar` do driver. Rodar apenas `java -cp bin view.Main`
> causa o erro `MySQL JDBC Driver não encontrado no classpath`.

## Solução de problemas

### `MySQL JDBC Driver não encontrado no classpath: com.mysql.cj.jdbc.Driver`

O programa foi executado sem o driver no classpath. Use `.\executar.ps1` ou inclua
`src/lib/mysql-connector-j-8.4.0.jar` no `-cp` do `java`.

### `Tutor com esse ID não existe`

O `id_tutor` informado não existe em `tb_tutor`. O sistema lista os tutores disponíveis
antes do cadastro; use um dos IDs exibidos.

### Acentuação quebrada no terminal

Use `.\executar.ps1` (configura UTF-8) ou execute o `java` com `-Dfile.encoding=UTF-8`.

### VS Code não reconhece o driver

Execute `Java: Clean Java Language Server Workspace` e recarregue a janela.
Confira em **Java Projects → Referenced Libraries** se o jar aparece.

## Estrutura

```
src/
  dao/        PetDAO, TutorDAO
  factory/    ConnectionFactory (conexão e leitura de db.properties)
  model/      Pet, Pessoa, Tutor, Veterinario, scheme.sql, limpar_duplicados.sql
  view/       Main (menu do sistema)
  lib/        mysql-connector-j-8.4.0.jar
bin/          classes compiladas (não versionado)
compilar.ps1  compila o projeto
executar.ps1  executa o projeto com o driver no classpath
```

> O projeto não usa Eclipse: `.classpath` e `.project` foram removidos.
