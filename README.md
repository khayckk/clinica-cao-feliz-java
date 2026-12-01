# clinica-cao-feliz-java

Sistema de cadastro de pets da Clínica Cão Feliz, em Java puro (sem Maven nem Gradle).

## Requisitos

- JDK 22
- VS Code com a extensão **Extension Pack for Java** (`vscjava.vscode-java-pack`)
- MySQL Server na porta `3306`

## Banco de dados

1. Execute o script `src/model/scheme.sql` para criar o banco `mydb` e as tabelas.
2. Se o seu MySQL usar outro usuário/senha, ajuste `src/factory/ConnectionFactory.java`.

## Executando no VS Code

Abra esta pasta como workspace. A extensão Java usa `.vscode/settings.json`:

- código-fonte: `src`
- saída compilada: `bin`
- bibliotecas: `src/lib/**/*.jar` (inclui o conector MySQL)

Para rodar, use o botão **Run** ou `F5` com a configuração **Main (Clínica Cão Feliz)**.

## Executando no terminal

```powershell
javac -cp "src/lib/mysql-connector-j-8.4.0.jar" -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp "bin;src/lib/mysql-connector-j-8.4.0.jar" view.Main
```

> O projeto não usa mais Eclipse: `.classpath` e `.project` foram removidos.
