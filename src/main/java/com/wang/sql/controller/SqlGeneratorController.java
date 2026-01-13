package com.wang.sql.controller;

import com.wang.sql.dto.GeneratorDTO;
import com.wang.sql.service.SqlGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SqlGeneratorController {

    @Autowired
    private SqlGeneratorService sqlGeneratorService;

    //上传模板
    @PostMapping("/sql/template/upload")
    public void uploadTemplate(){
        //调用sqlGeneratorService

    }



    /**
     * 根据模板生成对应sql
     * 1.调用sqlGeneratorService的generator方法,将该方法生成的文件返回给前端
     * 2.
     */
    @PostMapping("/sql/generator")
    public ResponseEntity<byte[]> generator(@RequestBody GeneratorDTO generatorDTO) {
        byte[] zipBytes = sqlGeneratorService.generator(generatorDTO);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=sql_scripts.zip")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(zipBytes);
    }


    //删除模板
    @PostMapping("/sql/template/delete")
    public void deleteTemplate(){

    }
}
