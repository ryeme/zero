package cn.ryeme.zero.util;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * 堆栈工具类.
 *
 * @author Liu Jian
 * @version v1.0.0 2024/9/12 20:40
 */
public class StackTraceUtil {

    /**
     * 获取堆栈最 top 层的信息.
     *
     * @param e      堆栈信息.
     * @param topNum 堆栈的层数.
     * @return 堆栈信息.
     */
    public static String topStack(Throwable e, int topNum) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        String stackTrace = sw.toString();
        String[] stackTraceLines = stackTrace.split("\n");
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < topNum && i < stackTraceLines.length; i++) {
            output.append(stackTraceLines[i]).append("\n");
        }
        return output.toString();
    }

    /**
     * 获取内部类(指定包名)的堆栈.
     *
     * @param e        异常信息.
     * @param packages 包名的前缀.
     * @return 打印堆栈的信息.
     */
    public static String getInternalStackTrace(Throwable e, String... packages) {
        if (packages.length == 0) {
            packages = new String[]{"cn.ryeme"};
        }
        StringBuilder sb = new StringBuilder(e.getClass().getCanonicalName() + ": " + e.getMessage());

        StackTraceElement[] stackTraceElements = e.getStackTrace();
        for (StackTraceElement elem : stackTraceElements) {
            for (String packageRoot : packages) {
                if (elem.getClassName().startsWith(packageRoot)) {
                    sb.append("\n\t").append(elem.toString());
                    break;
                }
            }
        }
        Throwable cause = e.getCause();
        if (cause != null) {
            sb.append("\nCaused by: ").append(topStack(cause, 3));
        }

        return sb.toString();
    }
}
