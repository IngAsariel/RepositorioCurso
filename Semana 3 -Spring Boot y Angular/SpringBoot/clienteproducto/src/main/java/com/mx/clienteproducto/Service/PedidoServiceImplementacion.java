package com.mx.clienteproducto.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.clienteproducto.Dominio.Pedido;
import com.mx.clienteproducto.Repository.IPedidoRepository;

@Service
public class PedidoServiceImplementacion implements IPedidoService{

    @Autowired
    private IPedidoRepository repository;

    @Override
    public void create(Pedido pedido) {
        repository.save(pedido);
    }

    @Override
    public List<Pedido> read() {
        return repository.findAll(Sort.by(Direction.ASC, "idPedido"));
    }

    @Override
    public void update(Pedido pedido) {
        repository.save(pedido);
    }

    @Override
    public void delete(Integer idPedido) {
        repository.deleteById(idPedido);
    }

    @Override
    public Pedido find(Integer idPedido) {
        return repository.findById(idPedido).orElse(null);
    }

    public List<Pedido> listByFecha(LocalDate fecha){
        return repository.findByFecha(fecha);
    }
}
