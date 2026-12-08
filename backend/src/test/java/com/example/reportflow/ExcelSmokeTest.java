package com.example.reportflow;

import com.alibaba.excel.EasyExcel;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 冒烟测试：只回答一个问题——EasyExcel 在当前环境（JDK 21 + POI）能不能读出 xlsx。
 * <p>
 * 不验证业务逻辑，不追求覆盖率。跑通了才敢往上写读取引擎。
 */
class ExcelSmokeTest {

    @Test
    void canReadXlsx() {
        File f = new File("src/test/resources/smoke.xlsx");
        assertTrue(f.exists(), "测试文件不存在: " + f.getAbsolutePath());

        // headRowNumber(0) = 第一行也当数据行，方便把原始表头一起打出来看
        List<Map<Integer, String>> rows = EasyExcel.read(f)
                .headRowNumber(0)
                .sheet()
                .doReadSync();

        assertFalse(rows.isEmpty(), "读出来是空的");

        System.out.println();
        System.out.println("========== 冒烟测试结果 ==========");
        System.out.println("总行数 = " + rows.size());
        for (int i = 0; i < Math.min(4, rows.size()); i++) {
            System.out.println("第 " + (i + 1) + " 行: " + rows.get(i));
        }
        System.out.println("==================================");
        System.out.println();
    }
}
