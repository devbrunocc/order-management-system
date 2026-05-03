package entities;

import enums.OrderStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static DateTimeFormatter DTF2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private LocalDateTime moment;
    private OrderStatus status;
    private Client client;
    private List<OrderItem> itens = new ArrayList<>();

    public Order() {}

    public Order(LocalDateTime moment, OrderStatus status, Client client, List<OrderItem> itens) {
        this.moment = moment;
        this.status = status;
        this.client = client;
        this.itens = itens;
    }

    public LocalDateTime getMoment() {
        return moment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Client getClient() {
        return client;
    }

    public List<OrderItem> getItens() {
        return itens;
    }

    public void addItens(OrderItem item) {
        itens.add(item);
    }
    public void removeItens(OrderItem item) {
        itens.remove(item);
    }
    public Double total(){
        double total = 0;
        for (OrderItem i : itens){
            total += i.subTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order moment:" + moment.format(DTF2) + "\n");
        sb.append("Order status:" + status + "\n");
        sb.append("Client:" + client.toString() + "\n");
        for ( OrderItem i : itens) {
            sb.append("Order itens:");
            sb.append(i.toString());
        }
        sb.append("Subtotal: " +total() + "\n");
        return sb.toString();
    }
}
