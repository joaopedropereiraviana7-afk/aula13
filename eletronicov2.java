import static java.lang.IO.*;


void main() {
    String senha = "1234";
    String msg = ""; //straling nula

    int tentativas  = 1; //valor inicial do loop
    while(tentativas <= 3){ //valor final do loop

        IO.print("Digite uma senha: ");
        String senha_fornecida = readln();

        if (senha_fornecida.equals(senha)) {
            msg = "liberado!";
        } else {
            msg = "negado";
        }
        tentativas += 1;
    }
    IO.println("Acesso: " + msg);
    IO.print("FIm do programa!");

}