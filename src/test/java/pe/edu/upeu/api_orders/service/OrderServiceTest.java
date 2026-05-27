package pe.edu.upeu.api_orders.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.upeu.api_orders.model.Order;
import pe.edu.upeu.api_orders.repository.OrderRepository;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService service;

    @Test
    void whenAmountGreaterThan1000_thenApplyDiscount() {

        Order order = new Order();
        order.setCustomer("Jhan Arly");
        order.setAmount(1200.0);

        when(repository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order result = service.createOrder(order);

        assertNotNull(result);
        assertEquals("Jhan Arly", result.getCustomer());
        assertEquals(1080.0, result.getAmount());

        verify(repository, times(1)).save(any(Order.class));
    }

    @Test
    void whenAmountLessOrEqual1000_thenDoNotApplyDiscount() {

        Order order = new Order();
        order.setCustomer("Maria");
        order.setAmount(800.0);

        when(repository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order result = service.createOrder(order);

        assertNotNull(result);
        assertEquals(800.0, result.getAmount());

        verify(repository, times(1)).save(any(Order.class));
    }

    @Test
    void shouldReturnAllOrders() {

        List<Order> orders = Arrays.asList(
                new Order(),
                new Order()
        );

        when(repository.findAll()).thenReturn(orders);

        List<Order> result = service.getAllOrders();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

}
