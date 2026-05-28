package org.example.miniprjss13.service;


import lombok.RequiredArgsConstructor;
import org.example.miniprjss13.model.constant.Status;
import org.example.miniprjss13.model.dto.SupplyCreateDTO;
import org.example.miniprjss13.model.entity.Supply;
import org.example.miniprjss13.repository.SupplyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplyService {
    private final SupplyRepository supplyRepository;

    public List<Supply> getAll() {
        return supplyRepository.findByIsDeletedFalse();
    }

    public Supply create(SupplyCreateDTO dto) {
        Supply supply = new Supply();
        supply.setName(dto.getName());
        supply.setDescription(dto.getDescription());
        supply.setPrice(dto.getPrice());
        supply.setQuantity(dto.getQuantity());
        supply.setCategory(dto.getCategory());
        supply.setStatus(Status.IN_STOCK);
        return supplyRepository.save(supply);
    }
    public Supply update(Long id,SupplyCreateDTO dto){
        Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supply not found with id: " + id));

        supply.setName(dto.getName());
        supply.setDescription(dto.getDescription());
        supply.setPrice(dto.getPrice());
        supply.setQuantity(dto.getQuantity());
        supply.setCategory(dto.getCategory());
        supply.setStatus(Status.IN_STOCK);
        return supplyRepository.save(supply);
    }

    public Supply patch(Long id, SupplyCreateDTO dto){
                Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supply not found with id: " + id));

             if(dto.getName()!=null){
                 supply.setName(dto.getName());
             }
             if(dto.getDescription()!=null) {
                 supply.setDescription(dto.getDescription());
             }
             if( dto.getPrice()!=null ){
                 supply.setPrice(dto.getPrice());
             }
             if(dto.getQuantity()!=null){
                 supply.setQuantity(dto.getQuantity());
             }
             if(dto.getCategory()!=null){
                 supply.setCategory(dto.getCategory());
             }
             return supplyRepository.save(supply);
    }

    public Supply delete(Long id){
        Supply supply = supplyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supply not found with id: " + id));
        supply.setDeleted(true);
        return supplyRepository.save(supply);
    }

    }








