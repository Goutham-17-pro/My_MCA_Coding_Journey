
interface CB {
    void callBack(int param);
}

class Clint implements CB {

    public void callBack(int p) {
        System.out.println("Callback called with " + p);
    }

    void nonIface() {
        System.out.println("Class that implements an interface may also define other methods, too.");
    }
}

class ANotherclint impliment  CB{

}