public class Mihilo extends Thread {
    private Contador contador;
    public Mihilo(Contador c){
        contador=c;
    }

    public void run(){
        for (int i=0; i<1000; i++){
            contador.incrementar();
        }
    }


}
