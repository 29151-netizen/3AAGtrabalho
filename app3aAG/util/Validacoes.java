package util;

public class Validacoes {
    private Validacoes() {
    }

    public static boolean nomeValido(String nome) {
        return !(nome == null || nome.trim().isEmpty() ||
                nome.matches(".*\\d+.*"));
    }

    public static String mensagemString(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro:o nome nao pode ser vazio";
        } else if (nome.matches(".*\\d+.*")) {
            return "Erro:o nome nao pode contar numeros";
        }
        return "";
    }

    public static boolean anoValida(int ano) {
        return ano >= 1980;

    }

    public static String mensagemErroano(int ano) {
        if (ano > 1980) {
            return "Erro: ano invalido";
        }
        return "";
    }

    public static boolean cilindradaValida(double cilindrada) {
        return cilindrada > 0;
    }

    public static String mensagemErroCilindrada(double cilindrada) {
    if (cilindrada <= 0) {
        return "Erro: cilindrada deve ser maior que zero.";
    }
    return "";
}

    public static boolean placaValido(String placa) {
        return !(placa == null || placa.trim().isEmpty());
    }

    public static String mensagemErroPlaca(String placa) {
        if (placa == null || placa.isEmpty()) {
            return "Erro: a placa não pode estar vazia.";
        }
        return "";
    }

}