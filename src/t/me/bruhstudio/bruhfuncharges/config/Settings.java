package t.me.bruhstudio.bruhfuncharges.config;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfuncharges.settings.SettingsAccess;
import t.me.bruhstudio.bruhfuncharges.storage.SqlFiles;

public final class Settings {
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
   private final JavaPlugin plugin;
   private Conf conf;
   private final Map<String, Long> burnBySource = new LinkedHashMap<>();
   private final Map<String, Integer> totalLimits = new LinkedHashMap<>();
   private static String[] _c_793c1b;
   private static byte[][] _b_6f42d1;

   public Settings(JavaPlugin var1) {
      this.plugin = var1;
   }

   public void load() {
      this._native_api_31();
   }

   public Conf conf() {
      return this._native_api_32();
   }

   public String databaseFile() {
      return this._native_api_33();
   }

   public boolean burnEnabled() {
      return this._native_api_34();
   }

   public long burnIntervalTicks() {
      return this._native_api_35();
   }

   public int burnWindow() {
      return this._native_api_36();
   }

   public long lifetime(String var1) {
      return this._native_api_37(var1);
   }

   public boolean weeklyEnabled() {
      return this._native_api_38();
   }

   public ZoneId weeklyZone() {
      return this._native_api_39();
   }

   public DayOfWeek weeklyDay() {
      return this._native_api_40();
   }

   public LocalTime weeklyTime() {
      return this._native_api_41();
   }

   public long privilegesPerRuble() {
      return this._native_api_42();
   }

   public long tokensPerCharge() {
      return this._native_api_43();
   }

   public int historyShown() {
      return this._native_api_44();
   }

   public int historyKept() {
      return this._native_api_45();
   }

   public int historyInMenu() {
      return this._native_api_46();
   }

   public boolean notifyGive() {
      return this._native_api_47();
   }

   public boolean notifyBurn() {
      return this._native_api_48();
   }

   public String statusPlaceholder() {
      return this._native_api_49();
   }

   public String defaultStatus() {
      return this._native_api_50();
   }

   public Map<String, Integer> totalLimits() {
      return this._native_api_51();
   }

   public int freeSlots() {
      return this._native_api_52();
   }

   public String sound(String var1) {
      return this._native_api_53(var1);
   }

   public String menu(String var1) {
      return this._native_api_54(var1);
   }

   private static void _sec_adcbb0() {
   }

   static {
      _native_clinit_55();
   }

   private static String _str_af9f1(int var0, int var1) {
      String var2 = _c_793c1b[var0];
      switch (var2 != null ? -655019984 : -564962695) {
         case -655019984:
            return var2;
         case -564962695:
            byte[] var3 = _b_6f42d1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -33,
               -104,
               103,
               -42,
               -56,
               112,
               -51,
               -1,
               -49,
               -8,
               37,
               79,
               22,
               -65,
               50,
               -86,
               -58,
               48,
               -114,
               66,
               -53,
               -16,
               -29,
               21,
               -120,
               -38,
               50,
               -45,
               10,
               -49,
               12,
               62
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -991399636 : 1441965904) {
                  case -991399636:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1580958683) {
                        case -1580958683:
                           continue;
                        default:
                           throw null;
                     }
                  case 1441965904:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_793c1b[var0] = var7;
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
      _b_6f42d1[0] = new byte[]{-124, -113, 79, -65, -87, 108, -10, -111, -23, -13, 20, 62};
      _b_6f42d1[1] = new byte[]{53, -99, 126, 59, 78, 83, -55, 9, 21, -21, 43, -65};
      _b_6f42d1[2] = new byte[]{-19, 51, 56, -98, -62, -63, -47, -118, -34, 78, 118, 2, 27};
      _b_6f42d1[3] = new byte[]{-7, 65, -6, 116, -83, -68, 91, 81, -90, 122, -75, -20, 106, 119};
      _b_6f42d1[4] = new byte[]{-63, 80, -110, -38, -50, -68, 108, -13, -47, 37, -63, 77, 20, 127, -57, -74, -106, -1, 110, 78, -41, 44, 16, 21};
      _b_6f42d1[5] = new byte[]{-44, -44, 92, -87, -128, 46, -32, -126, -103};
      _b_6f42d1[6] = new byte[]{115, -117, 18, 27, 43, 110, -69};
      _b_6f42d1[7] = new byte[]{96, -115, -36, -7, 99};
      _b_6f42d1[8] = new byte[]{-34, -48, -5, 82, -55, 57};
   }

   private void _native_api_31() {
      switch ((6472 * 6473 & 1) != 0 ? -271094079 : -1199384948) {
         case -1199384948:
            File var1 = new File(
               this.plugin.getDataFolder(),
               new String(
                  new char[]{
                     (char)('ꢕ' ^ '\ua8c6'),
                     (char)(17452 ^ 17481),
                     (char)(26160 ^ 26180),
                     (char)(21554 ^ 21574),
                     (char)(15900 ^ 15989),
                     (char)(9576 ^ 9478),
                     (char)('샻' ^ '삜'),
                     (char)(20258 ^ 20305),
                     (char)('츻' ^ '츕'),
                     (char)('\ue11d' ^ '\ue164'),
                     (char)('젥' ^ '졈'),
                     (char)(28070 ^ 28106)
                  }
               )
            );
            switch (!_jvm_bridge_56(var1) ? 1367993753 : -1284497448) {
               case 1367993753:
                  this.plugin
                     .saveResource(
                        new String(
                           new char[]{
                              (char)(8787 ^ 8704),
                              (char)(25745 ^ 25844),
                              (char)('襳' ^ '複'),
                              (char)('믴' ^ '뮀'),
                              (char)('퐢' ^ '푋'),
                              (char)('ꢪ' ^ '꣄'),
                              (char)(21611 ^ 21516),
                              (char)('뺽' ^ '뻎'),
                              (char)('뢩' ^ '뢇'),
                              (char)(16147 ^ 16234),
                              (char)(21852 ^ 21809),
                              (char)(19921 ^ 19901)
                           }
                        ),
                        ((-1759578922 ^ -1759578922) != 0)
                     );
               case -1284497448:
                  this.conf = new Conf(_jvm_bridge_57(var1), _str_af9f1(0, 492597768), this.plugin.getLogger());
                  this.burnBySource.clear();
                  switch (_jvm_bridge_58(this.conf, _str_af9f1(1, -2090110808)) ? -1021236392 : 1773064853) {
                     case -1021236392:
                        Conf var2 = _jvm_bridge_59(this.conf, _str_af9f1(1, -2090110808));
                        Iterator var3 = _jvm_bridge_60(var2).getKeys(((-240414362 + 240414362) != 0)).iterator();

                        label61:
                        while (true) {
                           switch (var3.hasNext() ? -350068188 : 547655929) {
                              case -350068188:
                                 String var7 = (String)var3.next();
                                 this.burnBySource.put(var7, _jvm_bridge_62(_jvm_bridge_61(var2, var7)));
                                 switch (-1774916515) {
                                    case -1774916515:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 547655929:
                                 break label61;
                              default:
                                 throw null;
                           }
                        }
                     case 1773064853:
                        break;
                     default:
                        throw null;
                  }

                  this.totalLimits.clear();
                  Conf var5 = _jvm_bridge_63(this.conf, _str_af9f1(2, 556974718));
                  Iterator var6 = _jvm_bridge_64(var5).getKeys((((31452753 ^ -31452753) + ((31452753 & -31452753) << 1)) != 0)).iterator();

                  while (true) {
                     switch (var6.hasNext() ? -967146893 : 1495268484) {
                        case -967146893:
                           String var4 = (String)var6.next();
                           this.totalLimits.put(var4, (int)_jvm_bridge_65(var5, var4));
                           switch (1724159145) {
                              case 1724159145:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1495268484:
                           return;
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case -271094079:
            throw null;
         default:
            throw null;
      }
   }

   private Conf _native_api_32() {
      switch ((2416 * 2417 & 1) != 0 ? -651695231 : -2120924272) {
         case -2120924272:
            return this.conf;
         case -651695231:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_33() {
      switch ((7480 * 7481 & 1) != 0 ? 945209334 : 1523987398) {
         case 945209334:
            throw null;
         case 1523987398:
            return new String(
               new char[]{
                  (char)(24227 ^ 24256),
                  (char)('蛈' ^ '蚠'),
                  (char)(7248 ^ 7217),
                  (char)(29853 ^ 29935),
                  (char)('\ue68b' ^ '\ue6ec'),
                  (char)(27984 ^ 27957),
                  (char)(9024 ^ 9011),
                  (char)(9905 ^ 9887),
                  (char)(19422 ^ 19386),
                  (char)(14891 ^ 14921)
               }
            );
         default:
            throw null;
      }
   }

   private boolean _native_api_34() {
      switch ((9170 * 9171 & 1) != 0 ? -1212443415 : 1659850212) {
         case -1212443415:
            throw null;
         case 1659850212:
            return _jvm_bridge_66(
               this.conf,
               new String(
                  new char[]{
                     (char)(16161 ^ 16227),
                     (char)('骬' ^ '髙'),
                     (char)(24493 ^ 24543),
                     (char)(20482 ^ 20588),
                     (char)(13480 ^ 13446),
                     (char)('鳼' ^ '鲹'),
                     (char)(29250 ^ 29228),
                     (char)('듹' ^ '뒘'),
                     (char)(31387 ^ 31481),
                     (char)(5518 ^ 5602),
                     (char)(30687 ^ 30650),
                     (char)(31273 ^ 31309)
                  }
               )
            );
         default:
            throw null;
      }
   }

   private long _native_api_35() {
      switch ((1898 * 1899 & 1) != 0 ? 2049321008 : -1112808536) {
         case -1112808536:
            return _jvm_bridge_67(
                  this.conf,
                  new String(
                     new char[]{
                        (char)(13068 ^ 13134),
                        (char)(20485 ^ 20592),
                        (char)(19701 ^ 19591),
                        (char)('褔' ^ '襺'),
                        (char)(20006 ^ 19976),
                        (char)(21044 ^ 21117),
                        (char)(15270 ^ 15304),
                        (char)('聃' ^ '耷'),
                        (char)(6502 ^ 6403),
                        (char)('顬' ^ '頞'),
                        (char)('\ue766' ^ '\ue710'),
                        (char)('裝' ^ '袼'),
                        (char)('魅' ^ '鬩'),
                        (char)(13366 ^ 13413),
                        (char)('袉' ^ '裬'),
                        (char)(20967 ^ 20868),
                        (char)(18788 ^ 18699),
                        (char)(12294 ^ 12392),
                        (char)(28811 ^ 28911),
                        (char)('\ue2c6' ^ '\ue2b5')
                     }
                  )
               )
               * (1144410989375841633L ^ 1144410989375841653L);
         case 2049321008:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_36() {
      switch ((2216 * 2217 & 1) != 0 ? 376592102 : -858291537) {
         case -858291537:
            return (int)_jvm_bridge_68(
               this.conf,
               new String(
                  new char[]{
                     (char)(16610 ^ 16544),
                     (char)(55183 ^ 55290),
                     (char)(37538 ^ 37584),
                     (char)(5063 ^ 5033),
                     (char)(59182 ^ 59136),
                     (char)(33395 ^ 33316),
                     (char)(5704 ^ 5665),
                     (char)(58715 ^ 58677),
                     (char)(24888 ^ 24924),
                     (char)(27872 ^ 27791),
                     (char)(61177 ^ 61070)
                  }
               )
            );
         case 376592102:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_37(String var1) {
      switch ((5625 * 5626 & 1) != 0 ? 988762850 : -1434340165) {
         case -1434340165:
            Long var2 = this.burnBySource.get(var1);

            return switch (var2 != null ? 1912667966 : 1766883188) {
               case 1766883188 -> _jvm_bridge_70(
               _jvm_bridge_69(
                  this.conf,
                  new String(
                     new char[]{
                        (char)(8187 ^ 8121),
                        (char)('\udef2' ^ '\ude87'),
                        (char)(27406 ^ 27516),
                        (char)(10722 ^ 10636),
                        (char)(24847 ^ 24865),
                        (char)('閮' ^ '闪'),
                        (char)(7162 ^ 7071),
                        (char)('쫭' ^ '쪋'),
                        (char)(26651 ^ 26746),
                        (char)('웡' ^ '요'),
                        (char)('\ueaf3' ^ '\uea9f'),
                        (char)(15623 ^ 15731)
                     }
                  )
               )
            );
               case 1912667966 -> {
                  yield var2;
                  switch (2049690654) {
                     case 2049690654:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 988762850:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_38() {
      switch ((8898 * 8899 & 1) != 0 ? 1203439744 : -681837765) {
         case -681837765:
            return _jvm_bridge_71(
               this.conf,
               new String(
                  new char[]{
                     (char)(21140 ^ 21187),
                     (char)(26131 ^ 26230),
                     (char)('꼺' ^ '꽟'),
                     (char)('뛑' ^ '뚺'),
                     (char)(9806 ^ 9762),
                     (char)(21966 ^ 21943),
                     (char)(25352 ^ 25382),
                     (char)(31013 ^ 31072),
                     (char)(10275 ^ 10317),
                     (char)('턠' ^ '텁'),
                     (char)('齼' ^ '鼞'),
                     (char)('꽞' ^ '꼲'),
                     (char)('臧' ^ '膂'),
                     (char)(26204 ^ 26168)
                  }
               )
            );
         case 1203439744:
            throw null;
         default:
            throw null;
      }
   }

   private ZoneId _native_api_39() {
      switch ((595 * 596 & 1) != 0 ? -1031953756 : -384510265) {
         case -1031953756:
            throw null;
         case -384510265:
            return ZoneId.of(
               _jvm_bridge_72(
                  this.conf,
                  new String(
                     new char[]{
                        (char)('腃' ^ '脔'),
                        (char)(16611 ^ 16518),
                        (char)(27023 ^ 27114),
                        (char)('좾' ^ '죕'),
                        (char)('落' ^ '葑'),
                        (char)('뻴' ^ '뺍'),
                        (char)(31207 ^ 31177),
                        (char)('鎪' ^ '鏰'),
                        (char)(15806 ^ 15825),
                        (char)(20243 ^ 20349),
                        (char)('햹' ^ '헜')
                     }
                  )
               )
            );
         default:
            throw null;
      }
   }

   private DayOfWeek _native_api_40() {
      switch ((9463 * 9464 & 1) != 0 ? -1888160147 : 327505256) {
         case -1888160147:
            throw null;
         case 327505256:
            return DayOfWeek.valueOf(
               _jvm_bridge_73(
                     this.conf,
                     new String(
                        new char[]{
                           (char)('\udac8' ^ '\uda9f'),
                           (char)('쵟' ^ '촺'),
                           (char)('춇' ^ '췢'),
                           (char)(31321 ^ 31282),
                           (char)('뀴' ^ '끘'),
                           (char)(12775 ^ 12702),
                           (char)(14969 ^ 14935),
                           (char)(23043 ^ 23111),
                           (char)('ꭋ' ^ 'ꬪ'),
                           (char)('ꍘ' ^ 'ꌡ')
                        }
                     )
                  )
                  .toUpperCase()
            );
         default:
            throw null;
      }
   }

   private LocalTime _native_api_41() {
      switch ((9590 * 9591 & 1) != 0 ? 1418322978 : -441559012) {
         case -441559012:
            return LocalTime.parse(
               _jvm_bridge_74(
                  this.conf,
                  new String(
                     new char[]{
                        (char)('貳' ^ '賤'),
                        (char)(7069 ^ 7160),
                        (char)(5022 ^ 5115),
                        (char)('譡' ^ '謊'),
                        (char)(6300 ^ 6384),
                        (char)(13935 ^ 13846),
                        (char)(7473 ^ 7455),
                        (char)(25509 ^ 25585),
                        (char)('诂' ^ '讫'),
                        (char)(12553 ^ 12644),
                        (char)(31409 ^ 31444)
                     }
                  )
               )
            );
         case 1418322978:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_42() {
      switch ((7560 * 7561 & 1) != 0 ? -1844822345 : 335018778) {
         case -1844822345:
            throw null;
         case 335018778:
            return _jvm_bridge_75(
               this.conf,
               new String(
                  new char[]{
                     (char)('\ue753' ^ '\ue710'),
                     (char)('\ue030' ^ '\ue051'),
                     (char)('킡' ^ '탒'),
                     (char)(6761 ^ 6657),
                     (char)(24228 ^ 24262),
                     (char)('퀙' ^ '큸'),
                     (char)(10408 ^ 10443),
                     (char)(9796 ^ 9775),
                     (char)('ꕤ' ^ 'ꕊ'),
                     (char)(12985 ^ 13033),
                     (char)(29837 ^ 29951),
                     (char)('윫' ^ '읂'),
                     (char)(8890 ^ 8908),
                     (char)(11064 ^ 11089),
                     (char)('蘐' ^ '虼'),
                     (char)('첧' ^ '쳂'),
                     (char)('\ud942' ^ '\ud925'),
                     (char)(5055 ^ 5082),
                     (char)('씅' ^ '앶'),
                     (char)(30221 ^ 30240),
                     (char)('땳' ^ '딣'),
                     (char)(24229 ^ 24256),
                     (char)(30204 ^ 30094),
                     (char)('騥' ^ '騈'),
                     (char)(20228 ^ 20310),
                     (char)(16962 ^ 16951),
                     (char)(15202 ^ 15104),
                     (char)('鋚' ^ '銶'),
                     (char)('醵' ^ '釐')
                  }
               )
            );
         default:
            throw null;
      }
   }

   private long _native_api_43() {
      switch ((975 * 976 & 1) != 0 ? 1780933683 : 1546909703) {
         case 1546909703:
            return _jvm_bridge_76(
               this.conf,
               new String(
                  new char[]{
                     (char)('\udefa' ^ '\udeb9'),
                     (char)(21066 ^ 21035),
                     (char)(25105 ^ 25186),
                     (char)(26092 ^ 25988),
                     (char)(11614 ^ 11580),
                     (char)(4353 ^ 4448),
                     (char)(20826 ^ 20793),
                     (char)(6157 ^ 6246),
                     (char)(9043 ^ 9085),
                     (char)('뢺' ^ '룮'),
                     (char)(6783 ^ 6672),
                     (char)(15709 ^ 15670),
                     (char)(13375 ^ 13402),
                     (char)(8449 ^ 8559),
                     (char)(13582 ^ 13693),
                     (char)('\ue100' ^ '\ue12d'),
                     (char)('隫' ^ '電'),
                     (char)(6378 ^ 6287),
                     (char)('빦' ^ '블'),
                     (char)(17149 ^ 17104),
                     (char)('鵥' ^ '鴦'),
                     (char)(31295 ^ 31319),
                     (char)(31729 ^ 31632),
                     (char)('ꎿ' ^ 'ꏍ'),
                     (char)('벉' ^ '볮'),
                     (char)(18728 ^ 18765)
                  }
               )
            );
         case 1780933683:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_44() {
      switch ((3656 * 3657 & 1) != 0 ? -165537701 : 1449399420) {
         case -165537701:
            throw null;
         case 1449399420:
            return (int)_jvm_bridge_77(
               this.conf,
               new String(
                  new char[]{
                     (char)(26263 ^ 26335),
                     (char)(27520 ^ 27625),
                     (char)(41264 ^ 41283),
                     (char)(44406 ^ 44290),
                     (char)(7201 ^ 7246),
                     (char)(33478 ^ 33460),
                     (char)(58257 ^ 58344),
                     (char)(22734 ^ 22752),
                     (char)(8370 ^ 8417),
                     (char)(47660 ^ 47684),
                     (char)(48181 ^ 48218),
                     (char)(52049 ^ 52006),
                     (char)(48599 ^ 48569)
                  }
               )
            );
         default:
            throw null;
      }
   }

   private int _native_api_45() {
      switch ((5843 * 5844 & 1) != 0 ? 1768231960 : 1342357311) {
         case 1342357311:
            return (int)_jvm_bridge_78(
               this.conf,
               new String(
                  new char[]{
                     (char)(32704 ^ 32648),
                     (char)(9491 ^ 9594),
                     (char)(43129 ^ 43018),
                     (char)(48645 ^ 48753),
                     (char)(27163 ^ 27252),
                     (char)(22522 ^ 22408),
                     (char)(23390 ^ 23335),
                     (char)(28382 ^ 28400),
                     (char)(9522 ^ 9593),
                     (char)(24473 ^ 24572),
                     (char)(29672 ^ 29592),
                     (char)(26929 ^ 26949)
                  }
               )
            );
         case 1768231960:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_46() {
      switch ((2022 * 2023 & 1) != 0 ? 2001080283 : 956038401) {
         case 956038401:
            return (int)_jvm_bridge_79(
               this.conf,
               new String(
                  new char[]{
                     (char)(25742 ^ 25798),
                     (char)(22936 ^ 23025),
                     (char)(39772 ^ 39727),
                     (char)(26744 ^ 26636),
                     (char)(23226 ^ 23253),
                     (char)(53775 ^ 53885),
                     (char)(45965 ^ 46068),
                     (char)(35071 ^ 35025),
                     (char)(28688 ^ 28761),
                     (char)(38542 ^ 38624),
                     (char)(48511 ^ 48434),
                     (char)(48763 ^ 48670),
                     (char)(16648 ^ 16742),
                     (char)(23022 ^ 22939)
                  }
               )
            );
         case 2001080283:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_47() {
      switch ((9005 * 9006 & 1) != 0 ? -379120098 : 288740398) {
         case -379120098:
            throw null;
         case 288740398:
            return _jvm_bridge_80(
               this.conf,
               new String(
                  new char[]{
                     (char)(13097 ^ 13159),
                     (char)(30887 ^ 30920),
                     (char)('믉' ^ '뮽'),
                     (char)('薯' ^ '藆'),
                     (char)(5373 ^ 5275),
                     (char)(9098 ^ 9203),
                     (char)('荽' ^ '荓'),
                     (char)(16453 ^ 16386),
                     (char)('툒' ^ '퉻'),
                     (char)('꒛' ^ 'ꓭ'),
                     (char)(30692 ^ 30593)
                  }
               )
            );
         default:
            throw null;
      }
   }

   private boolean _native_api_48() {
      switch ((4838 * 4839 & 1) != 0 ? 1661809084 : 2105243893) {
         case 1661809084:
            throw null;
         case 2105243893:
            return _jvm_bridge_81(
               this.conf,
               new String(
                  new char[]{
                     (char)(29704 ^ 29766),
                     (char)(21213 ^ 21170),
                     (char)(32217 ^ 32173),
                     (char)(7553 ^ 7656),
                     (char)('ꗮ' ^ 'ꖈ'),
                     (char)('늤' ^ '닝'),
                     (char)('衵' ^ '衛'),
                     (char)(10596 ^ 10534),
                     (char)(11534 ^ 11643),
                     (char)('ꅺ' ^ 'ꄈ'),
                     (char)('랝' ^ '럳')
                  }
               )
            );
         default:
            throw null;
      }
   }

   private String _native_api_49() {
      switch ((5630 * 5631 & 1) != 0 ? 1701822891 : 925911124) {
         case 925911124:
            return _jvm_bridge_82(
               this.conf,
               new String(
                  new char[]{
                     (char)('틵' ^ '특'),
                     (char)('풥' ^ '퓌'),
                     (char)(5294 ^ 5315),
                     (char)('鑟' ^ '鐶'),
                     (char)(5486 ^ 5402),
                     (char)('ꋬ' ^ 'ꊟ'),
                     (char)('쭓' ^ '쭽'),
                     (char)(26242 ^ 26321),
                     (char)(11083 ^ 11071),
                     (char)(23588 ^ 23621),
                     (char)('빓' ^ '븧'),
                     (char)('ꐦ' ^ 'ꑓ'),
                     (char)(32466 ^ 32417),
                     (char)(25319 ^ 25271),
                     (char)('郄' ^ '邨'),
                     (char)('\udbc9' ^ '\udba8'),
                     (char)('\uebde' ^ '\uebbd'),
                     (char)('깟' ^ '긺'),
                     (char)(19350 ^ 19454),
                     (char)(10083 ^ 9996),
                     (char)(26132 ^ 26232),
                     (char)('쳾' ^ '첚'),
                     (char)(7360 ^ 7333),
                     (char)(9659 ^ 9673)
                  }
               )
            );
         case 1701822891:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_50() {
      switch ((1234 * 1235 & 1) != 0 ? -151452164 : 1923836412) {
         case -151452164:
            throw null;
         case 1923836412:
            return _jvm_bridge_83(
               this.conf,
               new String(
                  new char[]{
                     (char)(25332 ^ 25272),
                     (char)('襎' ^ '褧'),
                     (char)(32112 ^ 32029),
                     (char)('\ue43b' ^ '\ue452'),
                     (char)(26167 ^ 26179),
                     (char)('\ud883' ^ '\ud8f0'),
                     (char)('뱮' ^ '뱀'),
                     (char)('贀' ^ '资'),
                     (char)(14196 ^ 14097),
                     (char)('觗' ^ '覱'),
                     (char)('콖' ^ '켷'),
                     (char)('\ue9c5' ^ '\ue9b0'),
                     (char)('셍' ^ '섡'),
                     (char)('\uec0f' ^ '\uec7b'),
                     (char)('\uded6' ^ '\ude85'),
                     (char)('ꥺ' ^ 'ꤎ'),
                     (char)('\ue235' ^ '\ue254'),
                     (char)('\udcf1' ^ '\udc85'),
                     (char)('醑' ^ '釤'),
                     (char)(5507 ^ 5616)
                  }
               )
            );
         default:
            throw null;
      }
   }

   private Map<String, Integer> _native_api_51() {
      switch ((6576 * 6577 & 1) != 0 ? -42465498 : 2090803363) {
         case -42465498:
            throw null;
         case 2090803363:
            return this.totalLimits;
         default:
            throw null;
      }
   }

   private int _native_api_52() {
      switch ((5664 * 5665 & 1) != 0 ? -501887563 : -1201436295) {
         case -1201436295:
            return (int)_jvm_bridge_84(
               this.conf,
               new String(
                  new char[]{
                     (char)(17695 ^ 17740),
                     (char)(24467 ^ 24571),
                     (char)(17207 ^ 17240),
                     (char)(15243 ^ 15355),
                     (char)(30669 ^ 30691),
                     (char)(44131 ^ 44069),
                     (char)(29281 ^ 29203),
                     (char)(34235 ^ 34270),
                     (char)(58451 ^ 58422),
                     (char)(55399 ^ 55348),
                     (char)(15508 ^ 15608),
                     (char)(60001 ^ 59918),
                     (char)(15828 ^ 15776),
                     (char)(39573 ^ 39654)
                  }
               )
            );
         case -501887563:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_53(String var1) {
      switch ((35 * 36 & 1) != 0 ? 1294101929 : 1494086246) {
         case 1294101929:
            throw null;
         case 1494086246:
            return _jvm_bridge_85(
               this.conf,
               new String(
                     new char[]{
                        (char)('\ue80f' ^ '\ue85c'),
                        (char)(5610 ^ 5509),
                        (char)(31904 ^ 31957),
                        (char)('\ude6f' ^ '\ude01'),
                        (char)('ꈲ' ^ 'ꉖ'),
                        (char)('遪' ^ '這'),
                        (char)(11403 ^ 11429)
                     }
                  )
                  + var1
            );
         default:
            throw null;
      }
   }

   private String _native_api_54(String var1) {
      switch ((4475 * 4476 & 1) != 0 ? 1465105146 : 1707044949) {
         case 1465105146:
            throw null;
         case 1707044949:
            return _jvm_bridge_86(
               this.conf,
               new String(
                     new char[]{(char)('뿺' ^ '뾷'), (char)(20801 ^ 20772), (char)('芠' ^ '苎'), (char)('誘' ^ '諭'), (char)(27518 ^ 27405), (char)(14078 ^ 14032)}
                  )
                  + var1
            );
         default:
            throw null;
      }
   }

   private static void _native_clinit_55() {
      _c_793c1b = new String[9];
      _b_6f42d1 = new byte[9][];
      _str_chunk_0();
      _sec_adcbb0();
   }

   private static boolean _jvm_bridge_56(File var0) {
      return SqlFiles.exists(var0);
   }

   private static YamlConfiguration _jvm_bridge_57(File var0) {
      return SettingsAccess.yaml(var0);
   }

   private static boolean _jvm_bridge_58(Conf var0, String var1) {
      return var0.has(var1);
   }

   private static Conf _jvm_bridge_59(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static ConfigurationSection _jvm_bridge_60(Conf var0) {
      return var0.raw();
   }

   private static String _jvm_bridge_61(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static long _jvm_bridge_62(String var0) {
      return Durations.parseMillis(var0);
   }

   private static Conf _jvm_bridge_63(Conf var0, String var1) {
      return var0.sub(var1);
   }

   private static ConfigurationSection _jvm_bridge_64(Conf var0) {
      return var0.raw();
   }

   private static long _jvm_bridge_65(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static boolean _jvm_bridge_66(Conf var0, String var1) {
      return var0.flag(var1);
   }

   private static long _jvm_bridge_67(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_68(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_69(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static long _jvm_bridge_70(String var0) {
      return Durations.parseMillis(var0);
   }

   private static boolean _jvm_bridge_71(Conf var0, String var1) {
      return var0.flag(var1);
   }

   private static String _jvm_bridge_72(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static String _jvm_bridge_73(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static String _jvm_bridge_74(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static long _jvm_bridge_75(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_76(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_77(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_78(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static long _jvm_bridge_79(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static boolean _jvm_bridge_80(Conf var0, String var1) {
      return var0.flag(var1);
   }

   private static boolean _jvm_bridge_81(Conf var0, String var1) {
      return var0.flag(var1);
   }

   private static String _jvm_bridge_82(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static String _jvm_bridge_83(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static long _jvm_bridge_84(Conf var0, String var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_85(Conf var0, String var1) {
      return var0.text(var1);
   }

   private static String _jvm_bridge_86(Conf var0, String var1) {
      return var0.text(var1);
   }
}
