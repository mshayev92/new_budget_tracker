package budget;

public interface Reportable {
	double getTotal();
	String report(String indent);
}
