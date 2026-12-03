package t.me.bruhstudio.bruhfuncharges.text;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.sound.Sound.Source;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.api.ValueScope;

public final class Texts {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private static final long CACHE_TTL_MS = 5000L;
   private static final java.util.UUID CONSOLE_ID = new java.util.UUID(0L, 0L);
   private final ValueScope scope;
   private final java.util.Map<TextCacheKey, CachedText> textCache = new java.util.concurrent.ConcurrentHashMap<>();
   private final java.util.Map<ValueCacheKey, CachedText> valueCache = new java.util.concurrent.ConcurrentHashMap<>();
   private static String[] _c_fb1dc0;
   private static byte[][] _b_7537b0;

   private record TextCacheKey(java.util.UUID playerId, String key, Map<String, String> placeholders) {
   }

   private record ValueCacheKey(java.util.UUID playerId, String key) {
   }

   private record CachedText(String value, long at) {
      boolean valid(long now) {
         return now - this.at < CACHE_TTL_MS;
      }
   }

   public Texts(ValueScope var1) {
      this.scope = var1;
   }

   public String raw(CommandSender var1, String var2, Map<String, String> var3) {
      return this._native_api_15(var1, var2, var3);
   }

   public String raw(CommandSender var1, String var2) {
      return this._native_api_16(var1, var2);
   }

   public String value(CommandSender var1, String var2) {
      return this._native_api_17(var1, var2);
   }

   public Component component(CommandSender var1, String var2, Map<String, String> var3) {
      return this._native_api_18(var1, var2, var3);
   }

   public void send(CommandSender var1, String var2, Map<String, String> var3) {
      this._native_api_19(var1, var2, var3);
   }

   public void send(CommandSender var1, String var2) {
      this._native_api_20(var1, var2);
   }

   public static String number(long var0) {
      return _native_api_21(var0);
   }

   public String date(CommandSender var1, long var2) {
      return this._native_api_22(var1, var2);
   }

   public String left(CommandSender var1, long var2) {
      return this._native_api_23(var1, var2);
   }

   public static void play(Player var0, String var1) {
      _native_api_24(var0, var1);
   }

   private static void _sec_a8ebc9() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_fbb14(int var0, int var1) {
      String var2 = _c_fb1dc0[var0];
      switch (var2 != null ? -953358948 : 1263901431) {
         case -953358948:
            return var2;
         case 1263901431:
            byte[] var3 = _b_7537b0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               99,
               46,
               33,
               -52,
               62,
               -36,
               -6,
               64,
               -127,
               53,
               -105,
               -19,
               -24,
               -83,
               -103,
               64,
               -81,
               -127,
               -87,
               81,
               121,
               11,
               29,
               -65,
               123,
               18,
               62,
               -105,
               50,
               -77,
               -44,
               -68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1007861005 : -1376866095) {
                  case -1376866095:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fb1dc0[var0] = var7;
                     return var7;
                  case 1007861005:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (772392912) {
                        case 772392912:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_7537b0[0] = new byte[]{49, 88, -73, -47, 54, -89, 96, 65, -44};
      _b_7537b0[1] = new byte[]{108, 22, -117};
      _b_7537b0[2] = new byte[]{-73, 90, -43, -28, -11};
      _b_7537b0[3] = new byte[]{-84, -47, 16, 11, -85, 34, -55, -105, 72, -48};
      _b_7537b0[4] = new byte[]{-62, 20, 100, -87, -59, -30, -69, 46, 33, 18, -38, -98};
      _b_7537b0[5] = new byte[]{49, -50, -93, -58, 54, 38, 112, 76, -56, -46, 28, -15};
      _b_7537b0[6] = new byte[]{58};
      _b_7537b0[7] = new byte[]{-112, -80, 56, -126, -114, 87, -24, 2, 61, -16, -125, -94, 65, 34};
      _b_7537b0[8] = new byte[]{-10, 113, 23, 44, -77, -121, -104, -96, 20, 127, -80, 3, 97, -6, -81, -80, 116, -39, -118, -79, -18, 64, 45, 83};
      _b_7537b0[9] = new byte[]{95, -118, 90, 78, 65, 106, -105, -64, -32};
      _b_7537b0[10] = new byte[]{-127, -15, -108, -1, -109, 14, 76};
      _b_7537b0[11] = new byte[]{-122, -110, -38, 25, -49};
      _b_7537b0[12] = new byte[]{-99, -33, 49, -74, -64, 44};
   }

   private String _native_api_15(CommandSender var1, String var2, Map<String, String> var3) {
      Player p = var1 instanceof Player ? (Player)var1 : null;
      java.util.UUID pid = p != null ? p.getUniqueId() : CONSOLE_ID;
      Map<String, String> ph = var3 == null || var3.isEmpty() ? Map.of() : Map.copyOf(var3);
      TextCacheKey cacheKey = new TextCacheKey(pid, var2, ph);
      long now = System.currentTimeMillis();
      CachedText cached = this.textCache.get(cacheKey);
      if (cached != null && cached.valid(now)) {
         return cached.value();
      }
      String res = this.scope.text(p, var2, ph);
      this.textCache.put(cacheKey, new CachedText(res, now));
      return res;
   }

   private String _native_api_16(CommandSender var1, String var2) {
      switch ((5150 * 5151 & 1) != 0 ? 415154036 : -788340374) {
         case -788340374:
            return _jvm_bridge_26(this, var1, var2, Map.of());
         case 415154036:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17(CommandSender var1, String var2) {
      Player p = var1 instanceof Player ? (Player)var1 : null;
      java.util.UUID pid = p != null ? p.getUniqueId() : CONSOLE_ID;
      ValueCacheKey cacheKey = new ValueCacheKey(pid, var2);
      long now = System.currentTimeMillis();
      CachedText cached = this.valueCache.get(cacheKey);
      if (cached != null && cached.valid(now)) {
         return cached.value();
      }
      String res = this.scope.value(p, var2);
      this.valueCache.put(cacheKey, new CachedText(res, now));
      return res;
   }

   private Component _native_api_18(CommandSender var1, String var2, Map<String, String> var3) {
      switch ((14 * 15 & 1) != 0 ? -1767502400 : 1725112360) {
         case -1767502400:
            throw null;
         case 1725112360:
            return ((TextComponent)_jvm_bridge_27().decoration(TextDecoration.ITALIC, ((-36517867 + 36517867) != 0)))
               .append(_jvm_bridge_28().deserialize(_jvm_bridge_29(this, var1, var2, var3)));
         default:
            throw null;
      }
   }

   private void _native_api_19(CommandSender var1, String var2, Map<String, String> var3) {
      switch ((6699 * 6700 & 1) != 0 ? -2106998734 : -940204797) {
         case -2106998734:
            throw null;
         case -940204797:
            var1.sendMessage(_jvm_bridge_30(this, var1, var2, var3));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_20(CommandSender var1, String var2) {
      switch ((8582 * 8583 & 1) != 0 ? -341579890 : -1128719526) {
         case -1128719526:
            _jvm_bridge_31(this, var1, var2, Map.of());
            return;
         case -341579890:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_21(long var0) {
      switch ((7357 * 7358 & 1) != 0 ? 138581877 : 708646049) {
         case 138581877:
            throw null;
         case 708646049:
            Locale var10000 = Locale.US;
            String var10001 = new String(new char[]{(char)('\udd3a' ^ '\udd1f'), (char)('艚' ^ '艶'), (char)('촥' ^ '쵁')});
            Object[] var10002 = new Object[2121058332 ^ 2121058333];
            var10002[-111675829 + 111675829] = var0;
            return String.format(var10000, var10001, var10002);
         default:
            throw null;
      }
   }

   private String _native_api_22(CommandSender var1, long var2) {
      switch ((5027 * 5028 & 1) != 0 ? 789079502 : -2133116156) {
         case -2133116156:
            return new SimpleDateFormat(
                  _jvm_bridge_32(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('貸' ^ '賌'),
                           (char)('ꬫ' ^ 'ꭂ'),
                           (char)('\ueb34' ^ '\ueb59'),
                           (char)('\ue371' ^ '\ue314'),
                           (char)(16672 ^ 16654),
                           (char)(19487 ^ 19579),
                           (char)(11891 ^ 11794),
                           (char)(19402 ^ 19390),
                           (char)('\ud8c0' ^ '\ud8a5')
                        }
                     )
                  )
               )
               .format(new Date(var2));
         case 789079502:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_23(CommandSender var1, long var2) {
      switch ((2907 * 2908 & 1) != 0 ? 557928822 : -1669183827) {
         case -1669183827:
            Duration var4 = Duration.ofMillis(Math.max(0L, var2));
            long var5 = var4.toDays();
            long var7 = (long)var4.toHoursPart();
            long var9 = (long)var4.toMinutesPart();
            long var11 = (long)var4.toSecondsPart();
            switch (var5 > 0L ? 1228002722 : -1799131933) {
               case -1799131933:
                  switch (var7 > 0L ? 1512052839 : 1119364445) {
                     case 1119364445:
                        return switch (var9 > 0L ? 189980516 : -985423704) {
                           case -985423704 -> _jvm_bridge_36(
                           this,
                           var1,
                           _str_fbb14(5, 1877969190),
                           Map.of(_str_fbb14(1, -422751891), String.valueOf(Math.max(1L, var11)), _str_fbb14(2, 1150622119), _str_fbb14(6, -843632279))
                        );
                           case 189980516 -> _jvm_bridge_35(
                              this,
                              var1,
                              _str_fbb14(4, 2642901),
                              Map.of(_str_fbb14(1, -422751891), String.valueOf(var9), _str_fbb14(2, 1150622119), String.valueOf(var11))
                           );
                           default -> throw null;
                        };
                     case 1512052839:
                        return _jvm_bridge_34(
                           this,
                           var1,
                           _str_fbb14(3, -1570990405),
                           Map.of(_str_fbb14(1, -422751891), String.valueOf(var7), _str_fbb14(2, 1150622119), String.valueOf(var9))
                        );
                     default:
                        throw null;
                  }
               case 1228002722:
                  return _jvm_bridge_33(
                     this,
                     var1,
                     _str_fbb14(0, 2029723430),
                     Map.of(_str_fbb14(1, -422751891), String.valueOf(var5), _str_fbb14(2, 1150622119), String.valueOf(var7))
                  );
               default:
                  throw null;
            }
         case 557928822:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_24(Player var0, String var1) {
      switch ((2465 * 2466 & 1) != 0 ? 1163509242 : 1376575779) {
         case 1163509242:
            throw null;
         case 1376575779:
            switch (var0 != null ? -2104011590 : -1533228966) {
               case -2104011590:
                  switch (var1 != null ? -1231616207 : 643266933) {
                     case -1231616207:
                        switch (!var1.isBlank() ? -2078992394 : 1392163287) {
                           case -2078992394:
                              String[] var2 = var1.trim().split(new String(new char[]{(char)(30124 ^ 30192), (char)(24380 ^ 24399), (char)('舦' ^ '舍')}));

                              float var3 = switch (var2.length > (158955861 ^ -158955860) + ((158955861 & -158955860) << 1) ? 1767619958 : 1466005270) {
                                 case 1466005270 -> 1.0F;
                                 case 1767619958 -> Float.parseFloat(var2[-134663202 + 134663203]);
                                 default -> throw null;
                              };

                              float var4 = switch (var2.length > (223275661 ^ -223275659) + ((223275661 & -223275659) << 1) ? -82210272 : -558667780) {
                                 case -558667780 -> 1.0F;
                                 case -82210272 -> Float.parseFloat(var2[-124696351 + 124696353]);
                                 default -> throw null;
                              };
                              var0.playSound(_jvm_bridge_38(_jvm_bridge_37(var2[720358835 ^ 720358835]), Source.MASTER, var3, var4));
                           case 1392163287:
                              break;
                           default:
                              throw null;
                        }
                     case 643266933:
                        break;
                     default:
                        throw null;
                  }
               case -1533228966:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_25() {
      _c_fb1dc0 = new String[13];
      _b_7537b0 = new byte[13][];
      _str_chunk_0();
      _sec_a8ebc9();
   }

   private static String _jvm_bridge_26(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static TextComponent _jvm_bridge_27() {
      return Component.empty();
   }

   private static MiniMessage _jvm_bridge_28() {
      return MiniMessage.miniMessage();
   }

   private static String _jvm_bridge_29(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static Component _jvm_bridge_30(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.component(var1, var2, var3);
   }

   private static void _jvm_bridge_31(Texts var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_32(Texts var0, CommandSender var1, String var2) {
      return var0.value(var1, var2);
   }

   private static String _jvm_bridge_33(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_34(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_35(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static String _jvm_bridge_36(Texts var0, CommandSender var1, String var2, Map var3) {
      return var0.raw(var1, var2, var3);
   }

   private static Key _jvm_bridge_37(String var0) {
      return Key.key(var0);
   }

   private static Sound _jvm_bridge_38(Key var0, Source var1, float var2, float var3) {
      return Sound.sound(var0, var1, var2, var3);
   }
}
