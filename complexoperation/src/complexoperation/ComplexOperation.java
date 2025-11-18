package complexoperation;

 abstract class ComplexOperation {
     protected int imag1;
     protected int real1;
     public ComplexOperation(int imag1,int real1)
     {
    	 this.imag1=imag1;
    	 this.real1=real1;
     }
     public abstract ComplexOperation add(ComplexOperation other);
     public abstract ComplexOperation sub(ComplexOperation other);
     public abstract ComplexOperation mul(ComplexOperation other);
     public abstract ComplexOperation div(ComplexOperation other);
     
     public String toString()
     {
    	 return "hi";
     }
}
