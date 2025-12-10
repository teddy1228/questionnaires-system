/*Choice 1xx*/
const SELECT_RADIO = {desc: 'Single Choice', value: '11'}
const SELECT_MULTI = {desc: 'Multiple Choice', value: '12'}
const SELECT_DROP = {desc: 'Drop-down Choice', value: '13'}

/*Fill 2xx*/
const FILL_SINGLE = {desc: 'Single Line', value: '21'}
const FILL_MULTI = {desc: 'Multiple Line', value: '22'}
const FILL_REGION = {desc: 'Region', value: '23'}
const FILL_DATE = {desc: 'Date', value: '24'}

/*Shortcut 3xx*/
const SHORTCUT_NAME = {desc: 'Name', value: '31'}
const SHORTCUT_NUMBER = {desc: 'Number', value: '32'}
const SHORTCUT_GENDER = {desc: 'Gender', value: '33'}
const SHORTCUT_BIRTHDAY = {desc: 'Birthday', value: '34'}
const SHORTCUT_ORIGIN = {desc: 'Origin', value: '35'}
const SHORTCUT_PHONE = {desc: 'Phone', value: '36'}
const SHORTCUT_EMAIL = {desc: 'Email', value: '37'}

/*Status*/
const UN_PUBLIC = {desc: 'Unpublished', value: 0}
const IS_PUBLIC = {desc: 'Published', value: 1}
const IS_STOP = {desc: 'Over', value: 2}

const DEV_URL = "http://localhost"
const DEV_PORT = ":8000"

export default {
  SELECT_RADIO,
  SELECT_MULTI,
  SELECT_DROP,
  FILL_SINGLE,
  FILL_MULTI,
  FILL_REGION,
  FILL_DATE,
  SHORTCUT_NAME,
  SHORTCUT_NUMBER,
  SHORTCUT_GENDER,
  SHORTCUT_BIRTHDAY,
  SHORTCUT_ORIGIN,
  SHORTCUT_PHONE,
  SHORTCUT_EMAIL,
  UN_PUBLIC,
  IS_PUBLIC,
  IS_STOP,
  DEV_URL,
  DEV_PORT
}
