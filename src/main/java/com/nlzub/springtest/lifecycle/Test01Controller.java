package com.nlzub.springtest.lifecycle;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/lifecycle/test01")
public class Test01Controller {

    // 2. String 응답하기
    @ResponseBody
    @RequestMapping("/1")
    public String testProject() {
        return "" +
                "<html>\n" +
                "   <head><title>테스트 프로젝트</title></head>\n" +
                "   <body>\n" +
                "       <h2>테스트 프로젝트 완성</h2>\n" +
                "       <h3>해당 프로젝트를 통해서 문제 풀이를 진행 합니다.</h3>\n" +
                "   </body>\n" +
                "</html>";
    }

    // 3. Map JSON 응답
    @ResponseBody
    @RequestMapping("/2")
    public Map<String, Integer> subject() {
        Map<String, Integer> subjectMap = new HashMap<>();
        subjectMap.put("국어", 80);
        subjectMap.put("수학", 90);
        subjectMap.put("영어", 85);

        return subjectMap;
    }


}
