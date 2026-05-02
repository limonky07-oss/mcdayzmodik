package ru.mcdayz.holdclick;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MacroLogger {
   private static File logFile;
   private static PrintWriter writer;
   private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
   private static boolean initialized = false;

   public static void init(File configDir) {
      if (!initialized) {
         try {
            File logsDir = new File(configDir, "mcdayz_logs");
            if (!logsDir.exists()) {
               logsDir.mkdirs();
            }

            String timestamp = (new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss")).format(new Date());
            logFile = new File(logsDir, "macro_debug_" + timestamp + ".log");
            writer = new PrintWriter(new FileWriter(logFile, true), true);
            initialized = true;
            log(MacroLogger.Level.INFO, "MacroLogger", "Логирование инициализировано: " + logFile.getAbsolutePath());
         } catch (IOException e) {
            System.err.println("[MacroLogger] Ошибка инициализации: " + e.getMessage());
            e.printStackTrace();
         }

      }
   }

   public static void log(Level level, String source, String message) {
      if (Settings.macroDebugEnabled && initialized && writer != null) {
         String timestamp = dateFormat.format(new Date());
         String logLine = String.format("%s %s [%s] %s", timestamp, level.getPrefix(), source, message);
         writer.println(logLine);
         writer.flush();
         if (Settings.macroDebugConsole) {
            System.out.println("[MacroLogger] " + logLine);
         }

      }
   }

   public static void logMacroState(String macroName, String state, String details) {
      log(MacroLogger.Level.DEBUG, macroName, String.format("State: %s | %s", state, details));
   }

   public static void logPacket(String macroName, String packetType, String details) {
      log(MacroLogger.Level.DEBUG, macroName, String.format("Packet: %s | %s", packetType, details));
   }

   public static void logSlotChange(String macroName, int fromSlot, int toSlot, boolean success) {
      String status = success ? "SUCCESS" : "FAILED";
      log(MacroLogger.Level.DEBUG, macroName, String.format("Slot: %d -> %d [%s]", fromSlot, toSlot, status));
   }

   public static void logError(String source, String message, Throwable throwable) {
      log(MacroLogger.Level.ERROR, source, message);
      if (throwable != null && initialized && writer != null) {
         throwable.printStackTrace(writer);
         writer.flush();
      }

   }

   public static void logWarning(String source, String message) {
      log(MacroLogger.Level.WARN, source, message);
   }

   public static void logInfo(String source, String message) {
      log(MacroLogger.Level.INFO, source, message);
   }

   public static void logTiming(String macroName, String action, long durationMs) {
      log(MacroLogger.Level.DEBUG, macroName, String.format("Timing: %s took %dms", action, durationMs));
   }

   public static void logActivation(String macroName, String trigger) {
      log(MacroLogger.Level.INFO, macroName, "=== ACTIVATED === Trigger: " + trigger);
   }

   public static void logCompletion(String macroName, boolean success, String reason) {
      String status = success ? "SUCCESS" : "FAILED";
      log(MacroLogger.Level.INFO, macroName, String.format("=== COMPLETED [%s] === Reason: %s", status, reason));
   }

   public static void close() {
      if (writer != null) {
         log(MacroLogger.Level.INFO, "MacroLogger", "Закрытие логгера");
         writer.close();
         writer = null;
      }

      initialized = false;
   }

   public static String getLogFilePath() {
      return logFile != null ? logFile.getAbsolutePath() : "Не инициализирован";
   }

   public static enum Level {
      DEBUG("[DEBUG]"),
      INFO("[INFO]"),
      WARN("[WARN]"),
      ERROR("[ERROR]");

      private final String prefix;

      private Level(String prefix) {
         this.prefix = prefix;
      }

      public String getPrefix() {
         return this.prefix;
      }
   }
}
