package com.sistema.pizzaria.models;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.springframework.hateoas.RepresentationModel;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@JsonIgnoreProperties({"enderecoModel.pedidos"})
@Entity
@Table(name = "tb_pedidos")
public class PedidoModel extends RepresentationModel<PedidoModel> {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID uuid;
	
	@ManyToOne
	@JoinColumn(name = "client_id")
	@JsonIgnoreProperties({"enderecos", "pedidos"})
	private ClienteModel clienteModel;
	
	
	private Boolean atendido;
	
	@ManyToOne
	@JoinColumn(name = "endereco_id")
	@JsonBackReference
	private EnderecoModel enderecoModel;
	

	
	@OneToMany(mappedBy = "pedidoModel", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<PedidoProductsModel> produtosPedidoModel;
	
	private Double pedidoPrice = 0.0;
	
	private Double troco;
	

	


	public PedidoModel(ClienteModel cliente) {
		
		this.clienteModel = cliente;
		atendido = false;
	}
	
	public PedidoModel() {
		
	}
	
	
	public EnderecoModel getEnderecoModel() {
		return enderecoModel;
	}

	public void setEnderecoModel(EnderecoModel enderecoModel) {
		this.enderecoModel = enderecoModel;
	}


	public Boolean getAtendido() {
		return atendido;
	}

	public void setAtendido(Boolean atendido) {
		this.atendido = atendido;
	}

	@Override
	public int hashCode() {
		return Objects.hash(uuid);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PedidoModel other = (PedidoModel) obj;
		return Objects.equals(uuid, other.uuid);
	}
	
	public List<PedidoProductsModel> getProdutosPedidoModel() {
	    return produtosPedidoModel;
	}
	
	
	public void setProdutosPedidoModel(List<PedidoProductsModel> produtosPedidoModel) {
	    this.produtosPedidoModel = produtosPedidoModel;
	}
	

	public UUID getUuid() {
		return uuid;
	}

	public void setUuid(UUID uuid) {
		this.uuid = uuid;
	}



	public ClienteModel getClienteModel() {
		return clienteModel;
	}

	public void setClienteModel(ClienteModel clienteModel) {
		this.clienteModel = clienteModel;
	}
	
	public Double getPedidoPrice() {
		return pedidoPrice;
	}

	public void setPedidoPrice() {
		if (produtosPedidoModel == null || produtosPedidoModel.isEmpty()) {
	        this.pedidoPrice = 0.0;
	        return;
	    }

	    this.pedidoPrice = produtosPedidoModel.stream()
	            .mapToDouble(prod -> {
	                double subtotal = 0.0;

	                if (prod.getPizzaModel() != null && prod.getPizzaModel().getPrice() != null) {
	                    subtotal += prod.getPizzaModel().getPrice() * prod.getQuantPizzas();
	                }
	                if (prod.getBebidasModel() != null && prod.getBebidasModel().getPrice() != null) {
	                    subtotal += prod.getBebidasModel().getPrice() * prod.getQuantBebidas();
	                }

	                return subtotal;
	            })
	            .sum();
	}

	public Double getTroco() {
		return troco;
	}

	public void setTroco(Double troco) {
		this.troco = troco;
	}
}

