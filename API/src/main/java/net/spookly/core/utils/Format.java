package net.spookly.core.utils;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

import com.hypixel.hytale.math.vector.Location;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import lombok.NonNull;

public final class Format {
   public static final Color BLACK = new Color(0);
   public static final Color DARK_BLUE = new Color(170);
   public static final Color DARK_GREEN = new Color(43520);
   public static final Color DARK_AQUA = new Color(43690);
   public static final Color DARK_RED = new Color(11141120);
   public static final Color DARK_PURPLE = new Color(11141290);
   public static final Color GOLD = new Color(16755200);
   public static final Color GRAY = new Color(11184810);
   public static final Color DARK_GRAY = new Color(5592405);
   public static final Color BLUE = new Color(5592575);
   public static final Color GREEN = new Color(5635925);
   public static final Color AQUA = new Color(5636095);
   public static final Color RED = new Color(16733525);
   public static final Color LIGHT_PURPLE = new Color(16733695);
   public static final Color YELLOW = new Color(16777045);
   public static final Color WHITE = new Color(16777215);
   public static final char SECTION = '§';
   private static final String VALID_CODES = "0123456789abcdefklmnorABCDEFKLMNOR";
   private static final Pattern PLACEHOLDER = Pattern.compile("%([a-zA-Z0-9_]+)%");
   public static final String SEPARATOR = "§7━━━━━━━━━━━━━━━━━━━━━━";

   private Format() {
   }

   public static Color fromCode(char code) {
      return switch (Character.toLowerCase(code)) {
         case '0' -> BLACK;
         case '1' -> DARK_BLUE;
         case '2' -> DARK_GREEN;
         case '3' -> DARK_AQUA;
         case '4' -> DARK_RED;
         case '5' -> DARK_PURPLE;
         case '6' -> GOLD;
         case '7' -> GRAY;
         case '8' -> DARK_GRAY;
         case '9' -> BLUE;
         default -> WHITE;
         case 'a' -> GREEN;
         case 'b' -> AQUA;
         case 'c' -> RED;
         case 'd' -> LIGHT_PURPLE;
         case 'e' -> YELLOW;
      };
   }

   public static char toCode(Color color) {
      if (color == null) {
         return 'f';
      } else {
         int rgb = color.getRGB() & 16777215;

         return switch (rgb) {
            case 0 -> '0';
            case 170 -> '1';
            case 43520 -> '2';
            case 43690 -> '3';
            case 5592405 -> '8';
            case 5592575 -> '9';
            case 5635925 -> 'a';
            case 5636095 -> 'b';
            case 11141120 -> '4';
            case 11141290 -> '5';
            case 11184810 -> '7';
            case 16733525 -> 'c';
            case 16733695 -> 'd';
            case 16755200 -> '6';
            case 16777045 -> 'e';
            default -> 'f';
         };
      }
   }

   public static String toHex(Color c) {
      return c == null ? "#ffffff" : String.format("#%02x%02x%02x", c.getRed(), c.getGreen(), c.getBlue());
   }

   public static Color fromHex(String hex) {
      if (hex != null && !hex.isEmpty()) {
         if (hex.startsWith("#")) {
            hex = hex.substring(1);
         }

         try {
            return new Color(Integer.parseInt(hex, 16));
         } catch (Exception var2) {
            return WHITE;
         }
      } else {
         return WHITE;
      }
   }

   public static String toCodeString(Color c) {
      return "" + '§' + toCode(c);
   }

   public static Color blend(Color c1, Color c2, float f) {
      f = Math.max(0.0F, Math.min(1.0F, f));
      float inv = 1.0F - f;
      return new Color((int)(c1.getRed() * inv + c2.getRed() * f), (int)(c1.getGreen() * inv + c2.getGreen() * f), (int)(c1.getBlue() * inv + c2.getBlue() * f));
   }

   public static String colorize(@Nullable String text) {
      if (text != null && text.contains("&")) {
         char[] chars = text.toCharArray();
         StringBuilder sb = new StringBuilder(chars.length);

         for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '&' && i + 1 < chars.length && "0123456789abcdefklmnorABCDEFKLMNOR".indexOf(chars[i + 1]) != -1) {
               sb.append('§').append(Character.toLowerCase(chars[++i]));
            } else {
               sb.append(chars[i]);
            }
         }

         return sb.toString();
      } else {
         return text;
      }
   }

   public static String strip(@Nullable String text) {
      return text == null ? "" : text.replaceAll("[&§][0-9a-fk-orA-FK-OR]", "");
   }

   public static Message toMessage(String text) {
      if (text != null && !text.isEmpty()) {
         List<Message> segments = new ArrayList<>();
         StringBuilder current = new StringBuilder();
         Color color = null;

         for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 167 && i + 1 < text.length()) {
               char code = Character.toLowerCase(text.charAt(i + 1));
               if (code >= '0' && code <= '9' || code >= 'a' && code <= 'f') {
                  if (current.length() > 0) {
                     Message seg = Message.raw(current.toString());
                     if (color != null) {
                        seg = seg.color(color);
                     }

                     segments.add(seg);
                     current = new StringBuilder();
                  }

                  color = fromCode(code);
                  i++;
                  continue;
               }

               if (Character.isLetterOrDigit(code)) {
                  i++;
                  continue;
               }
            }

            current.append(text.charAt(i));
         }

         if (current.length() > 0) {
            Message seg = Message.raw(current.toString());
            if (color != null) {
               seg = seg.color(color);
            }

            segments.add(seg);
         }

         if (segments.isEmpty()) {
            return Message.raw("");
         } else {
            return segments.size() == 1 ? segments.get(0) : Message.join(segments.toArray(new Message[0]));
         }
      } else {
         return Message.raw("");
      }
   }

   public static Format.Msg msg(@Nullable String template) {
      return new Format.Msg(template);
   }

   public static String titleCase(String input) {
      if (input != null && !input.isEmpty()) {
         StringBuilder sb = new StringBuilder();
         boolean cap = true;

         for (char c : input.toCharArray()) {
            if (Character.isWhitespace(c) || c == '_') {
               cap = true;
               sb.append(' ');
            } else if (cap) {
               sb.append(Character.toUpperCase(c));
               cap = false;
            } else {
               sb.append(Character.toLowerCase(c));
            }
         }

         return sb.toString();
      } else {
         return input;
      }
   }

   public static String itemName(String id) {
      if (id == null) {
         return "Unknown";
      } else {
         int i = id.indexOf(58);
         return titleCase(i >= 0 ? id.substring(i + 1) : id);
      }
   }

   public static String truncate(String s, int max) {
      if (s == null) {
         return "";
      } else {
         return s.length() <= max ? s : s.substring(0, max - 3) + "...";
      }
   }

   public static String roman(int n) {
      if (n > 0 && n <= 3999) {
         String[] M = new String[]{"", "M", "MM", "MMM"};
         String[] C = new String[]{"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
         String[] X = new String[]{"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
         String[] I = new String[]{"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
         return M[n / 1000] + C[n % 1000 / 100] + X[n % 100 / 10] + I[n % 10];
      } else {
         throw new IllegalArgumentException("1-3999");
      }
   }

   public static boolean isInt(String s) {
      try {
         Integer.parseInt(s);
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   public static int seed(String s) {
      if (s == null) {
         return 0;
      } else {
         int h = 0;

         for (char c : s.toCharArray()) {
            h = 31 * h + c;
         }

         return h;
      }
   }

   public static String duration(int ticks) {
      int s = ticks / 20;
      if (s < 60) {
         return s + "s";
      } else {
         int m = s / 60;
         s %= 60;
         if (m < 60) {
            return m + "m " + s + "s";
         } else {
            int h = m / 60;
            m %= 60;
            return h + "h " + m + "m";
         }
      }
   }

   public static String number(long n) {
      return String.format("%,d", n);
   }

   public static String decimal(double v, int dec) {
      return String.format("%." + dec + "f", v);
   }

   public static String loc(Location l) {
      if (l == null) {
         return "null";
      } else {
         Vector3d p = l.getPosition();
         return String.format("(%.1f, %.1f, %.1f)", p.getX(), p.getY(), p.getZ());
      }
   }

   public static String loc(Vector3d p) {
      return p == null ? "null" : String.format("(%.1f, %.1f, %.1f)", p.getX(), p.getY(), p.getZ());
   }

   public static String block(int x, int y, int z) {
      return String.format("(%d, %d, %d)", x, y, z);
   }

   public static List<String> wrap(String text, int maxLen, String prefix) {
      String[] words = text.split(" ");
      List<String> lines = new ArrayList<>();
      StringBuilder line = new StringBuilder();

      for (String word : words) {
         if (!word.equals("/newline") && line.length() + word.length() < maxLen) {
            if (line.length() > 0) {
               line.append(" ");
            }

            line.append(word);
         } else {
            if (line.length() > 0) {
               lines.add(prefix + line);
            }

            line = new StringBuilder(word.equals("/newline") ? "" : word);
         }
      }

      if (line.length() > 0) {
         lines.add(prefix + line);
      }

      return lines;
   }

   public static List<String> wrap(String text, int maxLen, Color c) {
      return wrap(text, maxLen, toHex(c));
   }

   public static String labelValue(String label, String value) {
      return toCodeString(GRAY) + label + ": " + toCodeString(YELLOW) + value;
   }

   public static String labelValue(String label, Color labelColor, String value, Color valueColor) {
      return toCodeString(labelColor) + label + ": " + toCodeString(valueColor) + value;
   }

   public static String count(int count, String noun) {
      return toCodeString(YELLOW) + count + " " + (count == 1 ? noun : noun + "s");
   }

   public static String count(int count, String singular, String plural) {
      return toCodeString(YELLOW) + count + " " + (count == 1 ? singular : plural);
   }

   public static String bullet(String text) {
      return toCodeString(GRAY) + "• " + toCodeString(WHITE) + text;
   }

   public static String bullet(String text, Color bulletColor, Color textColor) {
      return toCodeString(bulletColor) + "• " + toCodeString(textColor) + text;
   }

   public static String woolForColor(Color color) {
      if (color == null) {
         return "hytale:white_wool";
      } else if (color.equals(Color.RED)) {
         return "hytale:red_wool";
      } else if (color.equals(Color.BLUE)) {
         return "hytale:blue_wool";
      } else if (color.equals(Color.GREEN)) {
         return "hytale:green_wool";
      } else if (color.equals(Color.YELLOW)) {
         return "hytale:yellow_wool";
      } else if (color.equals(Color.CYAN)) {
         return "hytale:light_blue_wool";
      } else if (color.equals(Color.MAGENTA) || color.equals(Color.PINK)) {
         return "hytale:pink_wool";
      } else if (color.equals(Color.ORANGE)) {
         return "hytale:orange_wool";
      } else if (color.equals(Color.WHITE)) {
         return "hytale:white_wool";
      } else if (color.equals(Color.BLACK)) {
         return "hytale:black_wool";
      } else if (color.equals(Color.GRAY) || color.equals(Color.DARK_GRAY)) {
         return "hytale:gray_wool";
      } else {
         return color.equals(Color.LIGHT_GRAY) ? "hytale:light_gray_wool" : "hytale:white_wool";
      }
   }

   public static String woolForTeam(String teamName) {
      if (teamName == null) {
         return "hytale:white_wool";
      } else {
         String var1 = teamName.toLowerCase();

         return switch (var1) {
            case "red" -> "hytale:red_wool";
            case "blue" -> "hytale:blue_wool";
            case "green" -> "hytale:green_wool";
            case "yellow" -> "hytale:yellow_wool";
            case "aqua", "cyan" -> "hytale:light_blue_wool";
            case "pink" -> "hytale:pink_wool";
            case "orange" -> "hytale:orange_wool";
            case "white" -> "hytale:white_wool";
            case "black" -> "hytale:black_wool";
            case "gray", "grey" -> "hytale:gray_wool";
            default -> "hytale:white_wool";
         };
      }
   }

   public static final class C {
      public static final String BLACK = "§0";
      public static final String DARK_BLUE = "§1";
      public static final String DARK_GREEN = "§2";
      public static final String DARK_AQUA = "§3";
      public static final String DARK_RED = "§4";
      public static final String DARK_PURPLE = "§5";
      public static final String GOLD = "§6";
      public static final String GRAY = "§7";
      public static final String DARK_GRAY = "§8";
      public static final String BLUE = "§9";
      public static final String GREEN = "§a";
      public static final String AQUA = "§b";
      public static final String RED = "§c";
      public static final String LIGHT_PURPLE = "§d";
      public static final String YELLOW = "§e";
      public static final String WHITE = "§f";
      public static final String BOLD = "§l";
      public static final String ITALIC = "§o";
      public static final String UNDERLINE = "§n";
      public static final String STRIKE = "§m";
      public static final String MAGIC = "§k";
      public static final String RESET = "§r";

      private C() {
      }
   }

   public static final class Msg {
      private final String template;
      private final Map<String, String> placeholders = new HashMap<>();

      Msg(String template) {
         this.template = template != null ? template : "";
      }

      public Format.Msg with(@NonNull String key, @Nullable Object value) {
         this.placeholders.put(key.toLowerCase(), value != null ? value.toString() : "");
         return this;
      }

      public Format.Msg player(@Nullable PlayerRef p) {
         return this.with("player", p != null ? p.getUsername() : "Unknown");
      }

      public Format.Msg name(String n) {
         return this.with("name", n);
      }

      public Format.Msg amount(Number n) {
         return this.with("amount", n);
      }

      public Format.Msg count(int c) {
         return this.with("count", c);
      }

      public String format() {
         String result = this.template;
         if (!this.placeholders.isEmpty()) {
            Matcher m = Format.PLACEHOLDER.matcher(result);
            StringBuffer sb = new StringBuffer();

            while (m.find()) {
               String key = m.group(1).toLowerCase();
               m.appendReplacement(sb, Matcher.quoteReplacement(this.placeholders.getOrDefault(key, m.group(0))));
            }

            m.appendTail(sb);
            result = sb.toString();
         }

         return Format.colorize(result);
      }

      public void send(@NonNull PlayerRef player) {
         Players.msg(player, this.format());
      }

      public void warn(@NonNull PlayerRef player) {
         Players.warn(player, this.format());
      }
   }
}