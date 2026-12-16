import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;
import org.junit.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.time.LocalDate;
import java.util.*;

public class FreeMarkerTest {

    @Test
    public void test() {
        try {
            // new 出 Configuration 对象，参数为 FreeMarker 版本号
            Configuration configuration = new Configuration(Configuration.VERSION_2_3_32);
            // 指定模板文件所在的路径
            configuration.setDirectoryForTemplateLoading(new File("src/main/resources/templates"));
            // 设置模板文件使用的字符集
            configuration.setDefaultEncoding("utf-8");
            configuration.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
            configuration.setLogTemplateExceptions(false);
            configuration.setWrapUncheckedExceptions(true);
            configuration.setFallbackOnNullLoopVariable(false);
            configuration.setSQLDateAndTimeTimeZone(TimeZone.getDefault());
            configuration.setNumberFormat("0.######");  // now it will print 1000000
            // 创建模板对象，加载指定模板
            Template template = configuration.getTemplate("myweb.html.ftl");

            Map<String, Object> dataModel = new HashMap<>();
            dataModel.put("webTitle", "FREEMAKER测试页");
            dataModel.put("currentYear", LocalDate.now().getYear());
            List<Map<String, Object>> menuItems = new ArrayList<>();
            Map<String, Object> menuItem1 = new HashMap<>();
            menuItem1.put("url", "https://www.baidu.com");
            menuItem1.put("label", "百度");
            Map<String, Object> menuItem2 = new HashMap<>();
            menuItem2.put("url", "https://freemarker.apache.org/docs/pgui_quickstart_all.html");
            menuItem2.put("label", "FREEMAKER");
            menuItems.add(menuItem1);
            menuItems.add(menuItem2);
            dataModel.put("menuItems", menuItems);


            Writer out = new FileWriter("myweb.html");

            template.process(dataModel, out);

            // 生成文件后别忘了关闭哦
            out.close();


        } catch (IOException | TemplateException e) {
            throw new RuntimeException(e);
        }
    }
}
