package com.Arrayinterview;


interface In1 {
    void method1();
    void method2();

    default void method4() {
    }
}

interface In2 {
    void method2();
    void method3();

    default void method4() {
    }
}



//Duplicate default methods named method4 with the parameters () and () are inherited from the types In2 and In1
//A concrete class implementing an interface must implement all abstract methods.
  
