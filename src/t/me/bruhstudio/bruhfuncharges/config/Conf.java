package t.me.bruhstudio.bruhfuncharges.config;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.logging.Logger;
import org.bukkit.configuration.ConfigurationSection;

public final class Conf {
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
   private final ConfigurationSection section;
   private final String file;
   private final Logger log;
   private static String[] _c_193953;
   private static byte[][] _b_7a3b1b;

   public Conf(ConfigurationSection var1, String var2, Logger var3) {
      this.section = var1;
      this.file = var2;
      this.log = var3;
   }

   public boolean has(String var1) {
      return this._native_api_15(var1);
   }

   public String text(String var1) {
      return this._native_api_16(var1);
   }

   public long number(String var1) {
      return this._native_api_17(var1);
   }

   public boolean flag(String var1) {
      return this._native_api_18(var1);
   }

   public List<String> list(String var1) {
      return this._native_api_19(var1);
   }

   public Conf sub(String var1) {
      return this._native_api_20(var1);
   }

   public ConfigurationSection raw() {
      return this._native_api_21();
   }

   private IllegalArgumentException missing(String var1) {
      return this._native_api_22(var1);
   }

   private static void _sec_bda749() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_126251(int var0, int var1) {
      String var2 = _c_193953[var0];
      switch (var2 != null ? 1358849289 : 2065396409) {
         case 1358849289:
            return var2;
         case 2065396409:
            byte[] var3 = _b_7a3b1b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -54,
               70,
               117,
               31,
               121,
               109,
               -10,
               111,
               36,
               -70,
               87,
               54,
               103,
               58,
               -53,
               -72,
               104,
               -125,
               105,
               -14,
               -71,
               63,
               83,
               62,
               -76,
               58,
               55,
               55,
               -41,
               -48,
               26,
               -125
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1390305082 : -1432928166) {
                  case -1432928166:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_193953[var0] = var7;
                     return var7;
                  case -1390305082:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1493179308) {
                        case 1493179308:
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
      _b_7a3b1b[0] = new byte[]{81, 56, 80, 40, -95, 6, -40, 84, -16, -97, 127, 0, -90, 85};
      _b_7a3b1b[1] = new byte[]{125, 122, 118, -70, -42, 85, -95, -54, -109, -109, 69, -99, -52, 14, -56, 13, -111, -72, 127, 87, 12, 23, 86, -105};
      _b_7a3b1b[2] = new byte[]{-88, -117, 40, 4, 88, -78, -67, 118, 27};
      _b_7a3b1b[3] = new byte[]{-124, -58, -10, -14, 120, -32, 118};
      _b_7a3b1b[4] = new byte[]{115, 48, -117, 84, -44};
      _b_7a3b1b[5] = new byte[]{48, -21, 84, 50, -125, -63};
   }

   private boolean _native_api_15(String var1) {
      switch ((7546 * 7547 & 1) != 0 ? -1841000362 : 1589095036) {
         case -1841000362:
            throw null;
         case 1589095036:
            return this.section.contains(var1);
         default:
            throw null;
      }
   }

   private String _native_api_16(String var1) {
      switch ((192 * 193 & 1) != 0 ? 122891976 : 1716872519) {
         case 122891976:
            throw null;
         case 1716872519:
            switch (!this.section.contains(var1) ? -78396925 : -799674389) {
               case -799674389:
                  return this.section.getString(var1);
               case -78396925:
                  throw _jvm_bridge_24(this, var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private long _native_api_17(String var1) {
      switch ((904 * 905 & 1) != 0 ? 775382166 : 1117227477) {
         case 775382166:
            throw null;
         case 1117227477:
            switch (!this.section.contains(var1) ? -1991919275 : -2013703411) {
               case -2013703411:
                  return this.section.getLong(var1);
               case -1991919275:
                  throw _jvm_bridge_25(this, var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_18(String var1) {
      switch ((716 * 717 & 1) != 0 ? -2030533740 : -309434938) {
         case -2030533740:
            throw null;
         case -309434938:
            switch (!this.section.contains(var1) ? 153055327 : -1694019961) {
               case -1694019961:
                  return this.section.getBoolean(var1);
               case 153055327:
                  throw _jvm_bridge_26(this, var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<String> _native_api_19(String var1) {
      switch ((4723 * 4724 & 1) != 0 ? 253658852 : -1997045552) {
         case -1997045552:
            switch (!this.section.contains(var1) ? -355805907 : -760439788) {
               case -760439788:
                  return this.section.getStringList(var1);
               case -355805907:
                  throw _jvm_bridge_27(this, var1);
               default:
                  throw null;
            }
         case 253658852:
            throw null;
         default:
            throw null;
      }
   }

   private Conf _native_api_20(String var1) {
      switch ((2819 * 2820 & 1) != 0 ? -1256236291 : -32365962) {
         case -1256236291:
            throw null;
         case -32365962:
            ConfigurationSection var2 = this.section.getConfigurationSection(var1);
            switch (var2 == null ? 43336530 : -744267180) {
               case -744267180:
                  return new Conf(var2, this.file, this.log);
               case 43336530:
                  throw _jvm_bridge_28(this, var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private ConfigurationSection _native_api_21() {
      switch ((7474 * 7475 & 1) != 0 ? 1352172672 : -48197170) {
         case -48197170:
            return this.section;
         case 1352172672:
            throw null;
         default:
            throw null;
      }
   }

   private IllegalArgumentException _native_api_22(String var1) {
      switch ((8087 * 8088 & 1) != 0 ? 672673427 : -1979469853) {
         case -1979469853:
            String var10002 = this.file;
            String var10003 = this.section.getCurrentPath();
            String var4 = switch (this.section.getCurrentPath().isEmpty() ? -1749808909 : 790867620) {
               case -1749808909 -> {
                  yield "";
                  switch (1126436981) {
                     case 1126436981:
                     default:
                        throw null;
                  }
               }
               case 790867620 -> new String(new char[]{(char)('눢' ^ '눌')});
               default -> throw null;
            };
            String var3 = var10003;
            String var2 = var10002;
            return new IllegalArgumentException(
               new String(
                     new char[]{
                        (char)(9351 ^ 8378),
                        (char)('춱' ^ '즄'),
                        (char)('ꦃ' ^ '귁'),
                        (char)('쒪' ^ '쒊'),
                        (char)(29240 ^ 30213),
                        (char)(11406 ^ 10430),
                        (char)(5468 ^ 4381),
                        (char)('텑' ^ '픓'),
                        (char)('썝' ^ '윝'),
                        (char)(22614 ^ 23656),
                        (char)(12690 ^ 13739),
                        (char)(29700 ^ 28734),
                        (char)(27705 ^ 26625),
                        (char)('逳' ^ '逓')
                     }
                  )
                  + var2
                  + new String(new char[]{(char)(32234 ^ 32208), (char)('젲' ^ '젒')})
                  + var3
                  + var4
                  + var1
            );
         case 672673427:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_23() {
      _c_193953 = new String[6];
      _b_7a3b1b = new byte[6][];
      _str_chunk_0();
      _sec_bda749();
   }

   private static IllegalArgumentException _jvm_bridge_24(Conf var0, String var1) {
      return var0.missing(var1);
   }

   private static IllegalArgumentException _jvm_bridge_25(Conf var0, String var1) {
      return var0.missing(var1);
   }

   private static IllegalArgumentException _jvm_bridge_26(Conf var0, String var1) {
      return var0.missing(var1);
   }

   private static IllegalArgumentException _jvm_bridge_27(Conf var0, String var1) {
      return var0.missing(var1);
   }

   private static IllegalArgumentException _jvm_bridge_28(Conf var0, String var1) {
      return var0.missing(var1);
   }
}
