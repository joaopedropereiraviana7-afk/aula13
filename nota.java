import static java.lang.IO.*;


void main() {
    float soma_nota = 0;
    int alunos = 1; //valor inicial
    while(alunos <= 4){

        IO.print("Digite o nome do " + alunos + "º alunos: ");
        String nome = readln();

        int notas = 1;
        while(notas <= 4){
            IO.println("Digite a " + notas + "º nota: ");
            float nota_bimestra = Float.parseFloat(readln());
            soma_nota = soma_nota + nota_bimestra;
            notas = notas + 1;
        }
        float media = soma_nota / 4;
        IO.println("Média = " + media);
    }
}