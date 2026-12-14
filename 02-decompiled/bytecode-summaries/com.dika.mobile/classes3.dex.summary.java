// Compact Security-Complete Dalvik Bytecode Summary for classes3.dex
// Total Strings Indexed: 71572 of 71572 (511 security indicators preserved)
// Defined Classes: 8487

// === Security-Relevant Symbols, APIs & String Literals (511 matched — 100% preserved) ===
DES
Ljava/lang/ProcessBuilder;
MD5
RC4
SHA-1
SHA1
addJavascriptInterface
md5
setAllowFileAccess
setAllowFileAccessFromFileURLs
setAllowUniversalAccessFromFileURLs
setJavaScriptEnabled
sha-1
sha1
', appSecret='
Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/
Cannot serialize bundle value to SharedPreferences
Cannot serialize bundle value to SharedPreferences. Type
DELETE FROM 
DELETE FROM %s
DELETE FROM ab_test_table
DELETE FROM ab_test_table WHERE experiment_key='
DELETE FROM ab_test_table where time < 
DELETE FROM clear_message_record
DELETE FROM collect_info where id IN (
DELETE FROM conversation
DELETE FROM delete_message_record
DELETE FROM delete_message_record WHERE session_id = ? AND session_type = ? AND time <= ?
DELETE FROM event_history
DELETE FROM event_history where event_id IN (
DELETE FROM event_history where time < 
DELETE FROM friend_add_application
DELETE FROM friend_add_application WHERE 
DELETE FROM friend_add_application WHERE applicant_account=? AND recipient_account=? AND create_time=?
DELETE FROM friend_add_application WHERE server_id IN (
DELETE FROM friend_add_application WHERE server_id=?
DELETE FROM lstmsg
DELETE FROM lstmsg WHERE EXISTS (    SELECT 1 FROM temp_affected_sessions t     WHERE t.session_id = uid     AND t.session_type = sessiontype     AND t.remaining_count = 0)
DELETE FROM lstmsg where uid = '
DELETE FROM msg_pin WHERE session_id='
DELETE FROM msg_pin WHERE uuid='
DELETE FROM msghistory
DELETE FROM msghistory WHERE id=? AND sessiontype=?
DELETE FROM msghistory WHERE id=? AND sessiontype=? AND time>? AND time<?
DELETE FROM msghistory WHERE time <= ?
DELETE FROM msghistory where (id='
DELETE FROM msghistory where(id='
DELETE FROM quick_comment where uuid='
DELETE FROM roam_msg_has_more where session_id='
DELETE FROM session_stick_top
DELETE FROM session_stick_top WHERE session_id='
DELETE FROM super_tuser WHERE 
DELETE FROM super_tuser WHERE tid='
DELETE FROM system_msg
DELETE FROM system_msg where messageid='
DELETE FROM system_msg where type in(
DELETE FROM team_join_action
DELETE FROM team_join_action WHERE 
DELETE FROM team_join_action WHERE from_account=? AND target_account=? AND team_id=? AND team_type=? AND server_id IS NULL AND action_status=? AND update_time>=? AND update_time<=?
DELETE FROM team_join_action WHERE server_id IS NULL AND (action_status=? OR action_status=? ) AND update_time>=? AND update_time<=?
DELETE FROM team_join_action WHERE server_id=? AND team_id=? AND team_type=?
DELETE FROM tuser WHERE 
DELETE FROM tuser WHERE tid='
DELETE FROM uinfo where account='
DELETE from friend
DELETE from friend where account='
DELETE from robot
DELETE from user_tag
Error executing cipher_migrate: 
Error loading bundle from SharedPreferences. Values will be lost
Error reading value from SharedPreferences. Value dropped
Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.
INSERT INTO msghistory(uuid,serverid,time,content,msgtype,sessiontype,fromid,id,direct,status,status2,attach) SELECT uuid,serverid,time,content,msgtype,sessiontype,fromid,id,direct,status,status2,attach FROM src.msghistory
INSERT INTO temp_affected_sessions SELECT     m.id as session_id,     m.sessiontype as session_type,     COUNT(*) as total_count,     SUM(CASE WHEN m.time <= ? THEN 1 ELSE 0 END) as delete_count,     SUM(CASE WHEN m.time > ? THEN 1 ELSE 0 END) as remaining_count,     MAX(CASE WHEN ls.messageId IS NOT NULL AND ls.time <= ? THEN 1 ELSE 0 END) as latest_msg_deleted,     COALESCE(MAX(ls.unreadnum), 0) as original_unread_count,     0 as session_updated FROM msghistory m  LEFT JOIN lstmsg ls ON m.id = ls.uid AND m.sessiontype = ls.sessiontype GROUP BY m.id, m.sessiontype HAVING SUM(CASE WHEN m.time <= ? THEN 1 ELSE 0 END) > 0
INSERT INTO temp_latest_messages SELECT     m.id,     m.sessiontype,     m.uuid,     m.time,     m.content,     m.msgtype,     m.fromid,     m.attach,     m.status FROM msghistory m INNER JOIN (    SELECT         m2.id,         m2.sessiontype,         MAX(m2.time) as max_time,         MAX(m2.messageid) as max_auto_id     FROM msghistory m2     WHERE EXISTS (        SELECT 1 FROM temp_affected_sessions t         WHERE t.session_id = m2.id         AND t.session_type = m2.sessiontype         AND t.remaining_count > 0         AND t.latest_msg_deleted = 1    )     GROUP BY m2.id, m2.sessiontype) latest ON m.id = latest.id     AND m.sessiontype = latest.sessiontype     AND m.time = latest.max_time     AND m.messageid = latest.max_auto_id
INSERT OR IGNORE INTO lstmsg(uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order) SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM src.lstmsg
INVALID_PASSWORD
Key %s from sharedPreferences has type other than String: %s
Key %s from sharedPreferences has type other than double: %s
Key %s from sharedPreferences has type other than long: %s
Landroid/content/SharedPreferences$Editor;
Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
Landroid/content/SharedPreferences;
Landroid/text/method/PasswordTransformationMethod;
Lcom/kwai/koom/base/Monitor_SharedPreferencesKt;
Lcom/netease/nimlib/database/encrypt/SqlcipherDBHelper;
Lcom/netease/nimlib/database/encrypt/SqlcipherUpdateHook;
Ljavax/crypto/Cipher;
Ljavax/crypto/SecretKey;
Ljavax/crypto/spec/SecretKeySpec;
Ljavax/net/ssl/HostnameVerifier;
Ljavax/net/ssl/SSLSocketFactory;
Ljavax/net/ssl/X509TrustManager;
Lnet/zetetic/database/sqlcipher/SQLiteConnection;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase$CursorFactory;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase;
Lnet/zetetic/database/sqlcipher/SQLiteDatabaseHook;
MISSING_PASSWORD
PASSWORD_LOGIN_DISABLED
PRAGMA cipher_migrate;
Password cannot be empty
Password must be set
Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.
Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.
Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.
RESET_PASSWORD_EXCEED_LIMIT
RSAAsymmetric#createAndInitCipher RSA transformation = 
RSAAsymmetric#createAndInitCipher RSA_OAEP_1 transformation = 
RSAAsymmetric#createAndInitCipher RSA_OAEP_256 transformation = 
SELECT * FROM friend WHERE 
SELECT * FROM friend where flag!='0'
SELECT * FROM friend where flag!='0' and alias like 
SELECT * FROM friend_add_application
SELECT * FROM friend_add_application WHERE 
SELECT * FROM friend_add_application WHERE applicant_account=? AND recipient_account=? AND status=?
SELECT * FROM msghistory WHERE id = ? AND sessiontype = ? AND (time 
SELECT * FROM msghistory WHERE id = ? AND sessiontype = ? ORDER BY time 
SELECT * FROM msghistory WHERE uuid IN ('
SELECT * FROM team_join_action
SELECT * FROM team_join_action WHERE 
SELECT * FROM topic WHERE conversation_type=? AND target_id=? AND topic_id=? AND create_time=?
SELECT * FROM topic_trusted_interval WHERE conversation_type=? AND target_id=? AND topic_id=?
SELECT * FROM uinfo
SELECT COALESCE((SELECT seq FROM sqlite_sequence WHERE name = 'msghistory'), 0)
SELECT COALESCE(MAX(rowid), -1) AS max_rowid FROM 
SELECT COUNT(*) FROM (SELECT id, fromid, type FROM system_msg WHERE type IN (
SELECT COUNT(*) FROM friend_add_application WHERE read = ?
SELECT COUNT(*) FROM lstmsg WHERE uid = ? AND sessiontype = ?
SELECT COUNT(*) FROM sqlite_master WHERE type=? AND name=?
SELECT COUNT(*) FROM super_team WHERE id = ? AND CAST(valid_flag AS INTEGER)= 1 AND CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) FROM team WHERE id = ? AND CAST(valid_flag AS INTEGER)= 1 AND CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) FROM team_join_action WHERE read = ?
SELECT COUNT(*) from 
SELECT COUNT(*) from super_team where CAST(valid_flag AS  )= 1 and CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) from super_tuser where tid='
SELECT COUNT(*) from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and CAST(type AS INTEGER)= 
SELECT COUNT(*) from team where valid_flag='1' and member_flag='1'
SELECT COUNT(*) from team where valid_flag='1' and member_flag='1' and type='
SELECT COUNT(*) from tuser where tid='
SELECT COUNT(1) FROM delete_message_record WHERE uuid='
SELECT COUNT(1) FROM friend_add_application LIMIT 1
SELECT COUNT(1) FROM msghistory WHERE threadmsgidclient='
SELECT COUNT(1) FROM msghistory WHERE threadmsgidclient=? AND id=? AND sessiontype=?
SELECT COUNT(1) FROM session_stick_top WHERE session_id='
SELECT COUNT(1) FROM session_stick_top WHERE session_id=? AND session_type=?
SELECT COUNT(DISTINCT fromid) FROM system_msg WHERE type = ? AND status = ? AND unread = ?
SELECT ab_test_id,time,experiment_key,scheme_key,variates FROM ab_test_table ORDER BY time 
SELECT account FROM friend where alias='
SELECT account FROM friend where flag!='0'
SELECT account FROM uinfo where name='
SELECT account FROM user_tag where 
SELECT account from super_tuser where tid='
SELECT account from tuser where tid='
SELECT account, updatetime from uinfo where account 
SELECT account,alias FROM friend where flag!='0'
SELECT account,black from user_tag where account in (
SELECT account,nick FROM sender_nick
SELECT bits FROM super_tuser where tid='
SELECT bits FROM tuser where tid='
SELECT count(*) FROM ab_test_table
SELECT count(*) FROM event_history
SELECT count(*) FROM lstmsg where time = 
SELECT count(*) FROM msghistory WHERE 1=1
SELECT count(*) FROM robot where account='
SELECT count(*) FROM system_msg where unread=='1'
SELECT count(*) FROM system_msg where unread=='1' and type in(
SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id
SELECT event_id,id,time,content FROM event_history ORDER BY time 
SELECT event_id,id,time,content FROM event_history order by priority desc,time desc limit 
SELECT event_id,id,time,content FROM event_history where time < 
SELECT id from 
SELECT id from super_team where name='
SELECT id from team where id in ('
SELECT id from team where name='
SELECT id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute from 
SELECT id, sessiontype, COUNT(*) as unread_count FROM msghistory WHERE (
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute FROM 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from super_team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from super_team where name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and CAST(type AS INTEGER)= 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where valid_flag='1' and member_flag='1' and type='
SELECT id,session_id, session_type, start_time, start_server_id, start_client_id, stop_time, stop_server_id, stop_client_id FROM session_reliable_table WHERE session_id='
SELECT id,timetag from 
SELECT l.uid, l.fromuid, l.messageId, l.msgstatus, l.unreadnum, l.content, l.time, l.sessiontype, l.tag, l.msgtype, l.attach, l.extension, l.update_time, l.create_time, l.sort_order FROM lstmsg l INNER JOIN temp_affected_sessions t ON l.uid = t.session_id AND l.sessiontype = t.session_type WHERE t.session_updated = 1
SELECT l.uid, l.sessiontype FROM lstmsg l INNER JOIN temp_affected_sessions t ON l.uid = t.session_id AND l.sessiontype = t.session_type WHERE t.remaining_count = 0
SELECT l.uid, l.sessiontype, l.messageId, l.unreadnum FROM lstmsg l INNER JOIN temp_affected_sessions t ON l.uid = t.session_id AND l.sessiontype = t.session_type WHERE t.remaining_count = 0
SELECT max(time) FROM msghistory WHERE id=? AND sessiontype=? AND direct=1
SELECT max(time) FROM msghistory where id='
SELECT member_tt from 
SELECT member_tt from super_team where id='
SELECT member_tt from team where id='
SELECT messageid FROM msghistory WHERE uuid = ?
SELECT messageid FROM msghistory order by messageid desc LIMIT 1 OFFSET 0
SELECT messageid FROM msghistory where uuid='
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE fromid=? AND type IN (
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE type IN (
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE type=
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where type in(
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where type!=6 ORDER BY time desc LIMIT 
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where unread=='1'
SELECT msgid,serverid,tid,snapshot,bitmap FROM team_msg_ack where msgid='
SELECT name from 
SELECT name from super_team where id='
SELECT name from team where id='
SELECT nick from super_tuser where (tid = ? AND account = ?)
SELECT nick from tuser where (tid = ? AND account = ?)
SELECT operator, type, time, ext FROM quick_comment WHERE uuid='
SELECT rowid,id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute FROM 
SELECT server_id FROM team_join_action WHERE 
SELECT serverid FROM msghistory WHERE uuid=?
SELECT serverid FROM msghistory where uuid='
SELECT serverid FROM roam_msg_has_more WHERE session_id='
SELECT session_id, session_type FROM temp_affected_sessions WHERE remaining_count > 0  AND latest_msg_deleted = 1
SELECT session_id, session_type, ext, create_time, update_time FROM session_stick_top
SELECT session_id, session_type, original_unread_count FROM temp_affected_sessions WHERE remaining_count > 0 AND latest_msg_deleted = 0
SELECT session_id, session_type, time FROM session_read_record WHERE 
SELECT session_id,session_type,time from session_read_record where 
SELECT session_id,time FROM send_receipt_record
SELECT session_id,time,max_time,action_time FROM message_receipt
SELECT session_id,time,max_time,action_time FROM message_receipt where session_id in(
SELECT sqlcipher_export('encrypted')
SELECT sqlcipher_export('plaintext')
SELECT sum(unreadnum) FROM lstmsg
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids FROM tuser WHERE tid = ? AND account IN (
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from super_tuser where 
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from super_tuser where tid='
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from tuser where 
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from tuser where tid='
SELECT tid, bits FROM 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids FROM 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids FROM super_tuser WHERE tid = ? AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids FROM tuser WHERE tid = ? AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where account = ?  AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where account in (
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where tid='
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where account = ?  AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where account in (
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where tid='
SELECT tid,bits from super_tuser where account = ? 
SELECT tid,bits from super_tuser where account = ? and tid in (
SELECT tid,bits from super_tuser where account='
SELECT tid,bits from tuser where account = ? 
SELECT tid,bits from tuser where account = ? and tid in (
SELECT tid,bits from tuser where account='
SELECT time FROM clear_message_record WHERE session_id='
SELECT time FROM msghistory where uuid='
SELECT time FROM roam_msg_has_more WHERE session_id='
SELECT time FROM session_read_record where session_id='
SELECT time, action_time FROM session_read_record where session_id='
SELECT type FROM super_tuser where tid='
SELECT type FROM system_msg where messageid='
SELECT type FROM tuser where tid='
SELECT uid, fromuid, messageId, msgstatus, unreadnum, content, time, sessiontype, tag, msgtype, attach, extension, update_time, create_time, sort_order FROM lstmsg WHERE messageId IS NOT NULL AND messageId != ''
SELECT uid, sessiontype FROM lstmsg WHERE messageId IS NOT NULL AND messageId != ''
SELECT uid, sessiontype, unreadnum FROM lstmsg WHERE unreadnum > 0
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM lstmsg
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM lstmsg WHERE 
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM lstmsg WHERE sessiontype IN (
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM lstmsg WHERE uid=? AND sessiontype=?
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where 
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where unreadnum > 0 and 
SELECT uid,sessiontype from lstmsg where 
SELECT updatetime from uinfo where account='
SELECT uuid FROM delete_message_record WHERE uuid IN (
SELECT uuid FROM msghistory WHERE uuid IN (
SELECT uuid FROM revoke_message WHERE uuid=?
SELECT uuid FROM revoke_message where uuid='
SELECT uuid, session_id, operator, ext, create_time, update_time FROM msg_pin WHERE session_id='
SELECT uuid,session_id,session_type,time,server_id,from_account FROM delete_message_record WHERE session_id=? AND session_type=? ORDER BY time ASC, server_id ASC
SELECT valid_flag FROM super_team WHERE id = ?
SELECT valid_flag FROM team WHERE id = ?
STORAGE_PROVIDER_AWS_S3
SqlCipherResetTimetag save true
SqlcipherUpdateHook
TextInputLayout_passwordToggleContentDescription
TextInputLayout_passwordToggleDrawable
TextInputLayout_passwordToggleEnabled
TextInputLayout_passwordToggleTint
TextInputLayout_passwordToggleTintMode
The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin
UPDATE %s SET %s=?
UPDATE %s SET %s=? WHERE %s IN (%s)
UPDATE %s SET %s=? WHERE %s=?
UPDATE collect_info SET type='
UPDATE conversation SET last_read_time=? WHERE conversation_id=?
UPDATE conversation SET local_extension=? WHERE conversation_id=?
UPDATE conversation SET stick_top=? WHERE conversation_id=?
UPDATE conversation SET unread_count=?
UPDATE conversation SET unread_count=? WHERE conversation_id IN (
UPDATE friend SET flag='0',beflag='0' where account='
UPDATE friend SET flag='0',beflag='0',alias='' where account='
UPDATE lstmsg SET fromuid='
UPDATE lstmsg SET fromuid=? WHERE fromuid=?
UPDATE lstmsg SET messageId = '', content = '', msgstatus = ?, attach = '', unreadnum = 0, create_time = ?, update_time = ?
UPDATE lstmsg SET messageId = '', content = '', msgstatus = ?, attach = '', unreadnum = 0, create_time = ?, update_time = ? WHERE uid = ? AND sessiontype = ?
UPDATE lstmsg SET messageId = (    SELECT uuid     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), time = (    SELECT time     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), content = (    SELECT content     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), msgtype = (    SELECT msgtype     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), fromuid = (    SELECT fromid     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), attach = (    SELECT attach     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), msgstatus = (    SELECT status     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), update_time = ?, unreadnum = ? WHERE uid = ? AND sessiontype = ?
UPDATE lstmsg SET unreadnum = ? WHERE uid = ? AND sessiontype = ?
UPDATE lstmsg SET update_time = time, create_time = time, sort_order = time WHERE rowid IN (SELECT rowid FROM lstmsg ORDER BY time LIMIT 10000)
UPDATE msg_pin SET ext='
UPDATE msghistory SET ackcount=?,unackcount=? WHERE uuid=? AND (ackcount<? OR ackcount=?)
UPDATE msghistory SET acksend=? WHERE uuid IN (
UPDATE msghistory SET fromid='
UPDATE msghistory SET fromid=? WHERE fromid=?
UPDATE msghistory SET localext=? WHERE messageid=?
UPDATE msghistory SET status2=? WHERE uuid=?
UPDATE msghistory SET status=?WHERE messageid=?
UPDATE msghistory set
UPDATE msghistory set ackcount='
UPDATE msghistory set acksend='1' where uuid in(
UPDATE msghistory set callbackext='
UPDATE msghistory set callbackext=? where messageid=?
UPDATE msghistory set isblacked=? where uuid=?
UPDATE msghistory set localext='
UPDATE msghistory set status2='
UPDATE msghistory set status='
UPDATE roam_msg_has_more SET time='
UPDATE session_stick_top SET ext='
UPDATE super_tuser SET mute=? WHERE tid=? and account=?
UPDATE super_tuser SET valid=? WHERE tid=?
UPDATE super_tuser SET valid=? WHERE tid=? and account=?
UPDATE system_msg SET status='
UPDATE system_msg SET status=?
UPDATE system_msg SET status=? where id=? and fromid=? and type=? and status=?
UPDATE system_msg SET status=? where id=? and type=? and status=?
UPDATE system_msg SET unread='0'
UPDATE system_msg SET unread='0' where id=? and fromid=? and type=?
UPDATE system_msg SET unread='0' where messageid='
UPDATE system_msg SET unread='0' where type in(
UPDATE team_join_action SET action_status=?, update_time=?  WHERE action_status=? AND 
UPDATE team_join_action SET action_status=?, update_time=? WHERE (action_status=? AND (from_account=? OR target_account=?) AND team_id=? AND team_type=?)
UPDATE team_msg_ack set bitmap='
UPDATE temp_affected_sessions SET session_updated = 1 WHERE session_id = ? AND session_type = ?
UPDATE tuser SET mute=? WHERE tid=? and account=?
UPDATE tuser SET valid=? WHERE tid=?
UPDATE tuser SET valid=? WHERE tid=? and account=?
UPDATE uinfo set updatetime='
WEAK_PASSWORD
X-Goog-Api-Key
[Ljavax/net/ssl/TrustManager;
_id in (SELECT _id FROM t_cr order by _id limit 5)
access$getHostnameVerifier$cp
access$setHostnameVerifier$cp
android_credentials_TYPE_PASSWORD_CREDENTIAL
avd_hide_password
avd_show_password
cannot use binding in before onCreateView() or after onDestroyView() from 1.1.4. about [issue](https://github.com/hi-dhl/Binding/issues/31#issuecomment-1109733307)
cipher_migrate result = 
clearExperiment failed, sql=DELETE FROM ab_test_table
confirm_password
confirm_password_fail
design_password_eye
edit_password_selectable
etPassword
etPasswordAgain
execSQL
fetchDomainConfig: https://domain.hulekeji.com/domain/get
file is not a database，clear sqlcipher version
forget_password
getAllMyMemberBits sql = SELECT tid,bits from super_tuser where account = ? 
getAllMyMemberBits sql = SELECT tid,bits from tuser where account = ? 
getCipherSuite
getCipherSuite: 
getDefaultCipherSuites
getDefaultHostnameVerifier
getHostnameVerifier
getSSLSocketFactory
getSecretKey
getSharedPreferences
getSharedPreferences(...)
getSharedPreferencesInvoker
getSharedPreferencesKeysInvoker
getSqlcipherUpdateHook db file is null,dbName = 
getSqlcipherUpdateHook dbPath is empty
getSqlcipherUpdateHook error
getSqlcipherUpdateHook hook is null
getSqlcipherUpdateHook old sqlcipher version = 
getSqlcipherUpdateHook set hook of 
getSqlcipherUpdateHook uid = 
getSqlcipherUpdateHook version < 4, dbName = 
getSqlcipherVersion
getSslSocketFactory
getSupportedCipherSuites
hide_password_duration
hostnameVerifier
https://abt-online.netease.im/v1/api/abt/client/getExperimentInfo
https://android.bugly.qq.com/rqd/async
https://astat.bugly.cros.wr.pvp.net/:8180/rqd/async
https://astat.bugly.qcloud.com/rqd/async
https://check-ipv4.netease.im/
https://check-ipv6.netease.im/
https://checkip.amazonaws.com
https://domain.hulekeji.com/domain/get
https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/
https://h.trace.qq.com/kv
https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier=
https://hule.games.dikalive.com/Dika-web/betslots/?ver=1.0.2 
https://ifconfig.me/ip
https://ipinfo.io/ip
https://lbs.netease.im/lbs/chat.jsp
https://lbs.netease.im/lbs/conf.jsp
https://lbs.netease.im/lbs/nosconf
https://nosup-hz1.127.net
https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps
https://pic.vchat-onlie.com/country/flag/ic_pakistan.png
https://pipeline.qiniu.com
https://profile.csdnimg.cn/F/7/B/1_hmily_lcq
https://res.dikachat.com/face/advanced-beauty.zip
https://res.dikachat.com/mark/bg/bg_video_water_mark_txt
https://res.dikachat.com/mark/icon/ic_video_water_mark_txt_
https://res.dikalive.com/
https://res.dikalive.com/config/ai_face_processor3.bundle
https://res.dikalive.com/config/face_beautification3.bundle
https://statistic-overseas.yunxinfw.com
https://statistic.live.126.net
https://wannos.127.net/lbs
https://www.dikalive.com/
ic_password
input_password
invalid cipher text
invalid username or password
k_sqlcipher_reset_timetag
k_sqlcipher_rollback_main
k_sqlcipher_rollback_msg
load library sqlcipher failed
login_password_tip
mSharedPreferencesInvoker
mSharedPreferencesKeysInvoker
openFileOutput
password
passwordToggleContentDescription
passwordToggleDrawable
passwordToggleEnabled
passwordToggleTint
passwordToggleTintMode
password_error_input_again
password_login
password_toggle
password_toggle_content_description
path_password_eye
path_password_eye_mask_strike_through
path_password_eye_mask_visible
path_password_strike_through
please_input_room_password
please_set_room_password
queryAllMyMember sql = SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where account = ?  AND CAST(valid AS INTEGER)=1
queryAllMyMember sql = SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where account = ?  AND CAST(valid AS INTEGER)=1
rawExecSQL
rawQuery
rawQuery error
rawQuery exception: 
rawQueryWithDatabase
register_check_password
replaceAllExperiment failed to clear experiments, sql=DELETE FROM ab_test_table
reset_login_password
reset_password
reset_password_success
rlyPassword
rollbackSQLCipher
rollback_sql_cipher
room_password
room_set_password
room_set_password_tip
sSLSocketFactory
saveSqlCipherVersion: dbName=
secretKey
select conversation_id,type,stick_top,group_ids,local_extension,server_extension,last_message,last_message_status,unread_count,create_time,sort_order,update_time,is_local,last_read_time from conversation
select count(*) from msghistory
select count(*) from msghistory where msgtype in (
select msgtype,messageid,sessiontype,id,time,content,1 from msghistory where id='
select msgtype,messageid,sessiontype,id,time,content,count(*) from msghistory where content like 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg order by time desc
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg order by time desc limit 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where time <= 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where time >= 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where uid='
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where unreadnum > 0 AND sessiontype=
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where unreadnum > 0 order by time desc
setHostnameVerifier
setPassword
setSSLSocketFactory
setSavePassword
setSharedPreferencesInvoker
setSharedPreferencesKeysInvoker
sharedPreferencesInvoker
sharedPreferencesKeysInvoker
sharedPreferencesName
show_password_duration
sqlcipher
sqlcipherVersion
sqlcipher_reset
sqlcipher_version_
sqlcipherutils
sslSocketFactory
trustManager
two_passwords_are_different
update super_tuser set invitor_accid='
update super_tuser set mute=
update super_tuser set mute='
update super_tuser set valid='0' where tid='
update tuser set invitor_accid='
update tuser set mute='
update tuser set valid='0' where tid='
val$appSecret
x-goog-api-key
在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache 

// === Sample Defined Classes (0) ===
