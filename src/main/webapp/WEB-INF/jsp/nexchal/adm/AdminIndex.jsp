<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>


<section>
    <h2>신규가입회원 5건 목록</h2>
    <div class="local_desc02 local_desc">
        총회원수 1명 중 차단 0명, 탈퇴 : 0명
    </div>

    <div class="tbl_head01 tbl_wrap">
        <table>
            <caption>신규가입회원</caption>
            <thead>
                <tr>
                    <th scope="col">회원아이디</th>
                    <th scope="col">이름</th>
                    <th scope="col">닉네임</th>
                    <th scope="col">권한</th>
                    <th scope="col">포인트</th>
                    <th scope="col">수신</th>
                    <th scope="col">공개</th>
                    <th scope="col">인증</th>
                    <th scope="col">차단</th>
                    <th scope="col">그룹</th>
                </tr>
            </thead>
            <tbody>
                                    <tr>
                        <td class="td_mbid">admin</td>
                        <td class="td_mbname">최고관리자</td>
                        <td class="td_mbname sv_use">
                            <div><span class="sv_wrap"><a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" class="sv_member" title="최고관리자 자기소개" target="_blank" rel="nofollow" onclick="return false;"><span class="profile_img"><img src="http://121.184.4.122/img/no_profile.gif" alt="no_profile" width="22" height="22"></span> 최고관리자</a><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span><noscript class="sv_nojs"><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span></noscript></span></div>
                        </td>
                        <td class="td_num">10</td>
                        <td><a href="./point_list.php?sfl=mb_id&amp;stx=admin">1,905</a></td>
                        <td class="td_boolean">예</td>
                        <td class="td_boolean">예</td>
                        <td class="td_boolean">예</td>
                        <td class="td_boolean">아니오</td>
                        <td class="td_category"></td>
                    </tr>
                            </tbody>
        </table>
    </div>

    <div class="btn_list03 btn_list">
        <a href="./member_list.php">회원 전체보기</a>
    </div>

</section>


<section>
    <h2>최근게시물</h2>

    <div class="tbl_head01 tbl_wrap">
        <table>
            <caption>최근게시물</caption>
            <thead>
                <tr>
                    <th scope="col">그룹</th>
                    <th scope="col">게시판</th>
                    <th scope="col">제목</th>
                    <th scope="col">이름</th>
                    <th scope="col">일시</th>
                </tr>
            </thead>
            <tbody>
                <tr><td colspan="5" class="empty_table">자료가 없습니다.</td></tr>            </tbody>
        </table>
    </div>

    <div class="btn_list03 btn_list">
        <a href="http://121.184.4.122/bbs/new.php">최근게시물 더보기</a>
    </div>
</section>


<section>
    <h2>최근 포인트 발생내역</h2>
    <div class="local_desc02 local_desc">
        전체 20 건 중 5건 목록
    </div>

    <div class="tbl_head01 tbl_wrap">
        <table>
            <caption>최근 포인트 발생내역</caption>
            <thead>
                <tr>
                    <th scope="col">회원아이디</th>
                    <th scope="col">이름</th>
                    <th scope="col">닉네임</th>
                    <th scope="col">일시</th>
                    <th scope="col">포인트 내용</th>
                    <th scope="col">포인트</th>
                    <th scope="col">포인트합</th>
                </tr>
            </thead>
            <tbody>
                
                    <tr>
                        <td class="td_mbid"><a href="./point_list.php?sfl=mb_id&amp;stx=admin">admin</a></td>
                        <td class="td_mbname">최고관리자</td>
                        <td class="td_name sv_use">
                            <div><span class="sv_wrap"><a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" class="sv_member" title="최고관리자 자기소개" target="_blank" rel="nofollow" onclick="return false;"><span class="profile_img"><img src="http://121.184.4.122/img/no_profile.gif" alt="no_profile" width="22" height="22"></span> 최고관리자</a><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span><noscript class="sv_nojs"><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span></noscript></span></div>
                        </td>
                        <td class="td_datetime">2024-01-06 19:24:48</td>
                        <td>2024-01-06 첫로그인</td>
                        <td class="td_numbig">100</td>
                        <td class="td_numbig">1,905</td>
                    </tr>

                
                    <tr>
                        <td class="td_mbid"><a href="./point_list.php?sfl=mb_id&amp;stx=admin">admin</a></td>
                        <td class="td_mbname">최고관리자</td>
                        <td class="td_name sv_use">
                            <div><span class="sv_wrap"><a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" class="sv_member" title="최고관리자 자기소개" target="_blank" rel="nofollow" onclick="return false;"><span class="profile_img"><img src="http://121.184.4.122/img/no_profile.gif" alt="no_profile" width="22" height="22"></span> 최고관리자</a><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span><noscript class="sv_nojs"><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span></noscript></span></div>
                        </td>
                        <td class="td_datetime">2023-11-03 18:26:42</td>
                        <td>2023-11-03 첫로그인</td>
                        <td class="td_numbig">100</td>
                        <td class="td_numbig">1,805</td>
                    </tr>

                
                    <tr>
                        <td class="td_mbid"><a href="./point_list.php?sfl=mb_id&amp;stx=admin">admin</a></td>
                        <td class="td_mbname">최고관리자</td>
                        <td class="td_name sv_use">
                            <div><span class="sv_wrap"><a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" class="sv_member" title="최고관리자 자기소개" target="_blank" rel="nofollow" onclick="return false;"><span class="profile_img"><img src="http://121.184.4.122/img/no_profile.gif" alt="no_profile" width="22" height="22"></span> 최고관리자</a><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span><noscript class="sv_nojs"><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span></noscript></span></div>
                        </td>
                        <td class="td_datetime">2023-10-19 09:30:45</td>
                        <td>2023-10-19 첫로그인</td>
                        <td class="td_numbig">100</td>
                        <td class="td_numbig">1,705</td>
                    </tr>

                
                    <tr>
                        <td class="td_mbid"><a href="./point_list.php?sfl=mb_id&amp;stx=admin">admin</a></td>
                        <td class="td_mbname">최고관리자</td>
                        <td class="td_name sv_use">
                            <div><span class="sv_wrap"><a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" class="sv_member" title="최고관리자 자기소개" target="_blank" rel="nofollow" onclick="return false;"><span class="profile_img"><img src="http://121.184.4.122/img/no_profile.gif" alt="no_profile" width="22" height="22"></span> 최고관리자</a><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span><noscript class="sv_nojs"><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span></noscript></span></div>
                        </td>
                        <td class="td_datetime">2023-09-22 15:33:58</td>
                        <td>2023-09-22 첫로그인</td>
                        <td class="td_numbig">100</td>
                        <td class="td_numbig">1,605</td>
                    </tr>

                
                    <tr>
                        <td class="td_mbid"><a href="./point_list.php?sfl=mb_id&amp;stx=admin">admin</a></td>
                        <td class="td_mbname">최고관리자</td>
                        <td class="td_name sv_use">
                            <div><span class="sv_wrap"><a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" class="sv_member" title="최고관리자 자기소개" target="_blank" rel="nofollow" onclick="return false;"><span class="profile_img"><img src="http://121.184.4.122/img/no_profile.gif" alt="no_profile" width="22" height="22"></span> 최고관리자</a><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span><noscript class="sv_nojs"><span class="sv"><a href="http://121.184.4.122/bbs/memo_form.php?me_recv_mb_id=admin" rel="nofollow" onclick="win_memo(this.href); return false;">쪽지보내기</a>
<a href="http://121.184.4.122/bbs/formmail.php?mb_id=admin&amp;name=%EC%B5%9C%EA%B3%A0%EA%B4%80%EB%A6%AC%EC%9E%90&amp;email=pdXRy5jJ2cd4yqSRop.Qmqei" onclick="win_email(this.href); return false;" rel="nofollow">메일보내기</a>
<a href="http://121.184.4.122/bbs/profile.php?mb_id=admin" onclick="win_profile(this.href); return false;" rel="nofollow">자기소개</a>
<a href="http://121.184.4.122/bbs/new.php?mb_id=admin" class="link_new_page" onclick="check_goto_new(this.href, event);" rel="nofollow">전체게시물</a>
<a href="http://121.184.4.122/adm/member_form.php?w=u&amp;mb_id=admin" target="_blank" rel="nofollow">회원정보변경</a>
<a href="http://121.184.4.122/adm/point_list.php?sfl=mb_id&amp;stx=admin" target="_blank" rel="nofollow">포인트내역</a></span></noscript></span></div>
                        </td>
                        <td class="td_datetime">2023-08-06 14:43:37</td>
                        <td>2023-08-06 첫로그인</td>
                        <td class="td_numbig">100</td>
                        <td class="td_numbig">1,505</td>
                    </tr>

                            </tbody>
        </table>
    </div>

    <div class="btn_list03 btn_list">
        <a href="./point_list.php">포인트내역 전체보기</a>
    </div>
</section>

<iframe style="display:hidden" ></iframe>

