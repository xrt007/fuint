package com.fuint.module;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 默认 Controller，解决部分 module 未开启时的 404 提示。
 * 例如说，/bpm/** 路径，工作流
 *
 * @author 芋道源码
 */
@RestController
@RequestMapping("/logging")
@Slf4j
public class HomeController {

    @PostMapping("/setLevel")
    public ResponseEntity<?> setLevel(@RequestParam("category") String category,
                                      @RequestParam("level") String level)
    {
        LoggerContext loggerContext = (LoggerContext) LoggerFactory.getILoggerFactory();

        Logger logger = loggerContext.getLogger(category);
        Level oldLevel   = logger.getLevel();
        Level newLevel   = Level.toLevel(level);
        logger.setLevel(newLevel);

        Map<String, String> result = new HashMap<>();
        result.put("current", oldLevel == null ? "" : oldLevel.toString());
        result.put("new", newLevel.toString());
        result.put("category", category);

        return new ResponseEntity(result, HttpStatus.OK);
    }

    @GetMapping("/getLevel")
    public ResponseEntity<?> setLevel(@RequestParam("category") String category)
    {
        LoggerContext loggerContext = (LoggerContext) LoggerFactory.getILoggerFactory();

        Logger logger = loggerContext.getLogger(category);
        Level oldLevel   = logger.getLevel();
        Map<String, String> result = new HashMap<>();
        result.put("current", oldLevel == null ? "" : oldLevel.toString());
        result.put("category", category);

        return new ResponseEntity(result, HttpStatus.OK);
    }

}
