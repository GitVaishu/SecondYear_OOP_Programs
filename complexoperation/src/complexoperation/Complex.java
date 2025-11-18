package complexoperation;

 class Complex extends ComplexOperation {

	public Complex(int imag1, int real1) {
		super(imag1, real1);
		
	}

	@Override
	public ComplexOperation add(ComplexOperation other) {
		
		return new Complex(this.real1+other.real1,this.imag1+other.imag1);
	}

	@Override
	public ComplexOperation sub(ComplexOperation other) {
        return new Complex(this.real1 - other.real1, this.imag1 - other.imag1);

	}

	@Override
	public ComplexOperation mul(ComplexOperation other) {
		int realPart = this.real1 * other.real1 - this.imag1 * other.imag1;
        int imaginaryPart = this.real1 * other.imag1+ this.imag1 * other.real1;
        return new Complex(realPart, imaginaryPart);
	}

	@Override
	public ComplexOperation div(ComplexOperation other) {
		 int denominator = other.real1 * other.real1 + other.imag1 * other.imag1;
	        if (denominator == 0) {
	            throw new ArithmeticException("Division by zero is not allowed.");
	        }
	        int realPart = (this.real1 * other.real1 + this.imag1 * other.imag1) / denominator;
	        int imaginaryPart = (this.imag1 * other.real1 - this.real1 * other.imag1) / denominator;
	        return new Complex(realPart, imaginaryPart);
	}

	

}
