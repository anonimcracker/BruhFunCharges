package t.me.bruhstudio.bruhfuncharges.command;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfuncharges.ChargesPlugin;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.gui.Guis;
import t.me.bruhstudio.bruhfuncharges.text.Texts;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public final class ChargeShopCommand implements CommandExecutor {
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
   private final ChargesPlugin plugin;
   private static String[] _c_ad981d;
   private static byte[][] _b_dc9129;

   public ChargeShopCommand(ChargesPlugin var1) {
      this.plugin = var1;
   }

   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      return this._native_api_8(var1, var2, var3, var4);
   }

   private static void _sec_2d7676() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_197812(int var0, int var1) {
      String var2 = _c_ad981d[var0];
      switch (var2 != null ? -1056665562 : 1495796595) {
         case -1056665562:
            return var2;
         case 1495796595:
            byte[] var3 = _b_dc9129[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -20,
               -87,
               71,
               126,
               81,
               115,
               -103,
               -118,
               24,
               -93,
               -72,
               -35,
               -2,
               -92,
               37,
               -33,
               48,
               -118,
               -15,
               11,
               -22,
               -31,
               91,
               -10,
               -74,
               -99,
               106,
               98,
               -91,
               68,
               -91,
               33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 231513681 : 899731371) {
                  case 231513681:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (141079352) {
                        case 141079352:
                           continue;
                        default:
                           throw null;
                     }
                  case 899731371:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ad981d[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_dc9129[0] = new byte[]{83, -83, -49, 102, -83, 98, 26, -98, -24, -4, 61, -60, 27, -79};
      _b_dc9129[1] = new byte[]{125, -17, -23, -12, -40, 49, 99, 0, -119, -16, 7, 89, 115, -22, -117, 69, -17, -53, 74, -127, 121, -77, -13, 112};
      _b_dc9129[2] = new byte[]{23, 121, -75, 74, -23, -79, 125, -68, -66};
      _b_dc9129[3] = new byte[]{-84, -123, 106, -68, 94, 82, -73};
      _b_dc9129[4] = new byte[]{111, 48, 23, 26, -58};
      _b_dc9129[5] = new byte[]{116, -52, -49, 124, -55, 23};
   }

   private boolean _native_api_8(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((8685 * 8686 & 1) != 0 ? -678515701 : 1689428798) {
         case -678515701:
            throw null;
         case 1689428798:
            switch (var1 instanceof Player ? -760603305 : -75010037) {
               case -760603305:
                  Player var5 = (Player)var1;
                  _jvm_bridge_13(
                     _jvm_bridge_10(this.plugin),
                     var5,
                     _jvm_bridge_12(
                        _jvm_bridge_11(this.plugin),
                        new String(new char[]{(char)('줡' ^ '쥲'), (char)(13864 ^ 13888), (char)(8496 ^ 8543), (char)(22516 ^ 22404)})
                     ),
                     null,
                     Map.of()
                  );
                  return ((-458090265 ^ -458090266) != 0);
               case -75010037:
                  _jvm_bridge_15(
                     _jvm_bridge_14(this.plugin),
                     var1,
                     new String(
                        new char[]{
                           (char)(21745 ^ 21652),
                           (char)(22449 ^ 22467),
                           (char)(17140 ^ 17030),
                           (char)('씫' ^ '아'),
                           (char)(29133 ^ 29119),
                           (char)('쀋' ^ '쀥'),
                           (char)('쪆' ^ '쫳'),
                           (char)(23506 ^ 23457),
                           (char)('턤' ^ '텅'),
                           (char)(9152 ^ 9127),
                           (char)(12609 ^ 12580),
                           (char)(16370 ^ 16301),
                           (char)('豚' ^ '谹'),
                           (char)(16093 ^ 16050),
                           (char)(19380 ^ 19418),
                           (char)('뤯' ^ '륜'),
                           (char)('낗' ^ '냸'),
                           (char)('\ud81a' ^ '\ud876'),
                           (char)(17537 ^ 17636)
                        }
                     )
                  );
                  return ((-936753399 ^ -936753400) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_9() {
      _c_ad981d = new String[6];
      _b_dc9129 = new byte[6][];
      _str_chunk_0();
      _sec_2d7676();
   }

   private static Guis _jvm_bridge_10(ChargesPlugin var0) {
      return var0.guis();
   }

   private static Settings _jvm_bridge_11(ChargesPlugin var0) {
      return var0.settings();
   }

   private static String _jvm_bridge_12(Settings var0, String var1) {
      return var0.menu(var1);
   }

   private static void _jvm_bridge_13(Guis var0, Player var1, String var2, Menu var3, Map var4) {
      var0.open(var1, var2, var3, var4);
   }

   private static Texts _jvm_bridge_14(ChargesPlugin var0) {
      return var0.texts();
   }

   private static void _jvm_bridge_15(Texts var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }
}
