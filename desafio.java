void main() {

    for(int i = 4; i >= 1; i--){
        for(int j = i; j >= j--){
            IO.print("*");
        }
        IO.println();
    }
}