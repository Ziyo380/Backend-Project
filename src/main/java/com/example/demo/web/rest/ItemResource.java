package com.example.demo.web.rest;

import com.example.demo.entity.Item;
import com.example.demo.service.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/item")
public class ItemResource {
    private final ItemService itemService;
    public ItemResource(ItemService itemService){
        this.itemService=itemService;
    }
    @PostMapping
    public ResponseEntity save(Item item){
        Item result=itemService.save(item);
        return ResponseEntity.ok(result);
    }
    @PutMapping
    public ResponseEntity update(@RequestBody Item item){
        if(item.getId()==null){
            return ResponseEntity.badRequest().build();
        }
        Item result=itemService.save(item);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/{id}")
    public ResponseEntity getone(@PathVariable Long id){
        Item result=itemService.findById(id);
        return ResponseEntity.ok(result);
    }
    @GetMapping
    public ResponseEntity getAll(){
        List<Item> items=itemService.findAll();
        return ResponseEntity.ok(items);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        itemService.delete(id);
        return ResponseEntity.ok("Qator Ochirildi");
    }
}
