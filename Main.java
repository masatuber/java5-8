public class Main {
  public static void main(String[] args) {
    Parent p = new Child(); p.method("Child");
  }
}

// p.method("Child");は親クラスにはない文字列型のメソッド実行する