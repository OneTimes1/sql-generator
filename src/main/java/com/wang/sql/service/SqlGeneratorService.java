package com.wang.sql.service;

import com.wang.sql.dto.GeneratorDTO;

public interface SqlGeneratorService {
    byte[] generator(GeneratorDTO generatorDTO);
}
