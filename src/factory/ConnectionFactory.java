package factory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    private static final String URL_PADRAO =
            "jdbc:mysql://localhost:3306/mydb"
            + "?useSSL=false"
            + "&allowPublicKeyRetrieval=true"
            + "&serverTimezone=America/Sao_Paulo"
            + "&characterEncoding=UTF-8";

    private static final String USUARIO_PADRAO = "root";
    private static final String SENHA_PADRAO = "";

    private static final Properties CONFIGURACAO = carregarConfiguracao();

    private ConnectionFactory() {
    }

    private static Properties carregarConfiguracao() {
        Properties configuracao = new Properties();
        Path arquivo = Path.of("db.properties");

        if (Files.isRegularFile(arquivo)) {
            try (InputStream entrada = Files.newInputStream(arquivo)) {
                configuracao.load(entrada);
            } catch (IOException e) {
                System.err.println("Aviso: não foi possível ler db.properties ("
                        + e.getMessage() + "). Usando a configuração padrão.");
            }
        }

        return configuracao;
    }

    private static String valor(String chave, String padrao) {
        String propriedade = System.getProperty(chave);
        if (propriedade != null && !propriedade.isBlank()) {
            return propriedade;
        }

        String variavelAmbiente = System.getenv(chave.toUpperCase().replace('.', '_'));
        if (variavelAmbiente != null && !variavelAmbiente.isBlank()) {
            return variavelAmbiente;
        }

        return CONFIGURACAO.getProperty(chave, padrao);
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Driver MySQL não encontrado no classpath. "
                    + "Inclua src/lib/mysql-connector-j-8.4.0.jar no -cp ao executar o programa "
                    + "(use os scripts compilar.ps1 e executar.ps1).", e);
        }

        return DriverManager.getConnection(
                valor("db.url", URL_PADRAO),
                valor("db.user", USUARIO_PADRAO),
                valor("db.password", SENHA_PADRAO));
    }
}
