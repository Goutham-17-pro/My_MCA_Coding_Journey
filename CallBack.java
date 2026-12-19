
interface CallBack {
    void callBack(int param);
}

class Clint implements CallBack {

    public void callBack(int p) {
        System.out.println("Callback called with " + p);
    }

    void nonIface() {
        System.out.println("Class that implements an interface may also define other methods, too.");
    }
}

class TestYear {
    public static void main(String[] args) {

        CallBack c = new Clint();

        c.callBack(42);
    }
}


