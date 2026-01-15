package model.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Contract {
	
	private Integer number;
	private LocalDate date;
	private Double totalValue;
	
	private List<Instaliment> instaliment = new ArrayList<>();
	
	public Contract() {
	}

	public Contract(Integer number, LocalDate date, Double totalValue) {
		this.number = number;
		this.date = date;
		this.totalValue = totalValue;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Double getTotalValue() {
		return totalValue;
	}

	public void setTotalValue(Double totalValue) {
		this.totalValue = totalValue;
	}
	
	public void addinstaliment(LocalDate dueDate, Double amount) {
		Instaliment instaliment = new Instaliment(dueDate, amount);
		this.instaliment.add(instaliment);
	}
	
	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();

	    for (Instaliment ins : instaliment) {
	        if (ins != null) {
	            sb.append(ins.getDueDate())
	              .append(" - ")
	              .append(ins.getAmount())
	              .append("\n");
	        }
	    }

	    return sb.toString();
	}

}
