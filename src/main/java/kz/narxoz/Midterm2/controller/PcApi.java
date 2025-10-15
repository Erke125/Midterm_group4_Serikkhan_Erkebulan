package kz.narxoz.Midterm2.controller;

import kz.narxoz.Midterm2.dto.PcDto;
import kz.narxoz.Midterm2.service.PcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/pc")
public class PcApi {

    @Autowired
    public PcService pcService;


    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(pcService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>(pcService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addPc(@RequestBody PcDto pcDto){
        pcService.addPc(pcDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePc(@PathVariable(name = "id") Long id,
                                      @RequestBody PcDto pcDto){
        pcService.updatePc(id,pcDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePc(@PathVariable(name = "id") Long id){
        if (pcService.deletePc(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
