package com.example.demo.service;

import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository itemRepository;
    public ItemService(ItemRepository itemRepository){
        this.itemRepository=itemRepository;
    }
    public Item save(Item item){
        return itemRepository.save(item);
    }
    public List<Item> findAll(){
        return itemRepository.findAll();
    }
    public Item findById(Long id){
        return itemRepository.findById(id).orElse(null);
    }
    public void delete(Long id){
        itemRepository.deleteById(id);
    }
}
