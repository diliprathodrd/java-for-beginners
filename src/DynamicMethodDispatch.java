class AA {
    public void show() {
        System.out.println("in A show");
    }
}

class BB extends AA {
    public void show() {
        System.out.println("in B show");
    }
}

class CC extends AA {
    public void show() {
        System.out.println("in C show");
    }
}

public class DynamicMethodDispatch {
    static void main(String[] args) {
        AA aa = new AA();
        aa.show();

        aa = new BB();
        aa.show();

        aa = new CC();
        aa.show();
    }
}
