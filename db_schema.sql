--
-- PostgreSQL database dump
--

\restrict 3FAkp52oaGv5NGm37psxjLGc3edBbJs6ebUOBiPluFlugNjEd4zML1U2FkeIweU

-- Dumped from database version 16.6
-- Dumped by pg_dump version 18.3

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: timescaledb; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS timescaledb WITH SCHEMA public;


--
-- Name: EXTENSION timescaledb; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION timescaledb IS 'Enables scalable inserts and complex queries for time-series data (Community Edition)';


--
-- Name: csv_tables; Type: SCHEMA; Schema: -; Owner: postgres
--

CREATE SCHEMA csv_tables;


ALTER SCHEMA csv_tables OWNER TO postgres;

--
-- Name: tiger; Type: SCHEMA; Schema: -; Owner: postgres
--

CREATE SCHEMA tiger;


ALTER SCHEMA tiger OWNER TO postgres;

--
-- Name: tiger_data; Type: SCHEMA; Schema: -; Owner: postgres
--

CREATE SCHEMA tiger_data;


ALTER SCHEMA tiger_data OWNER TO postgres;

--
-- Name: topology; Type: SCHEMA; Schema: -; Owner: postgres
--

CREATE SCHEMA topology;


ALTER SCHEMA topology OWNER TO postgres;

--
-- Name: SCHEMA topology; Type: COMMENT; Schema: -; Owner: postgres
--

COMMENT ON SCHEMA topology IS 'PostGIS Topology schema';


--
-- Name: fuzzystrmatch; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS fuzzystrmatch WITH SCHEMA public;


--
-- Name: EXTENSION fuzzystrmatch; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION fuzzystrmatch IS 'determine similarities and distance between strings';


--
-- Name: postgis; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS postgis WITH SCHEMA public;


--
-- Name: EXTENSION postgis; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION postgis IS 'PostGIS geometry and geography spatial types and functions';


--
-- Name: postgis_tiger_geocoder; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS postgis_tiger_geocoder WITH SCHEMA tiger;


--
-- Name: EXTENSION postgis_tiger_geocoder; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION postgis_tiger_geocoder IS 'PostGIS tiger geocoder and reverse geocoder';


--
-- Name: postgis_topology; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS postgis_topology WITH SCHEMA topology;


--
-- Name: EXTENSION postgis_topology; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION postgis_topology IS 'PostGIS topology spatial types and functions';


--
-- Name: object_on_map_type; Type: TYPE; Schema: public; Owner: postgres
--

CREATE TYPE public.object_on_map_type AS ENUM (
    'HEXAGON',
    'POLYGON',
    'POINT'
);


ALTER TYPE public.object_on_map_type OWNER TO postgres;

--
-- Name: get_information_by_selected_product(); Type: PROCEDURE; Schema: public; Owner: postgres
--

CREATE PROCEDURE public.get_information_by_selected_product()
    LANGUAGE plpgsql
    AS $$
DECLARE
    required_product_id bigint := 1;
    layers              bigint[];
    layer               bigint;
BEGIN
    layers = ARRAY(SELECT layer_id
                   FROM layer_in_product
                   WHERE product_id = required_product_id);
    FOREACH layer IN ARRAY layers
        LOOP
            RAISE NOTICE 'Layer ID: %', layer;
        end loop;
END;
$$;


ALTER PROCEDURE public.get_information_by_selected_product() OWNER TO postgres;

--
-- Name: insert_from_csv(); Type: PROCEDURE; Schema: public; Owner: postgres
--

CREATE PROCEDURE public.insert_from_csv()
    LANGUAGE plpgsql
    AS $$
    BEGIN
        INSERT INTO public.feature (full_name, located_name)
        SELECT
            full_name,
            located_name
        FROM csv_tables.feature
        ON CONFLICT DO NOTHING;

        INSERT INTO public.h3 (hex_index, longitude, latitude, size, region_id)
        SELECT
            hex_index,
            longitude,
            latitude,
            size,
            region_id
        FROM csv_tables.h3
        ON CONFLICT DO NOTHING;

        INSERT INTO public.feature_in_h3 (feature_id, h3_id, feature_measurement, date_of)
        SELECT
            pf.id,
            ph.id,
            cfih.feature_measurement,
            cfih.date_of
        FROM csv_tables.feature_in_h3 cfih
            JOIN csv_tables.feature cf on cfih.feature_id = cf.id
            JOIN csv_tables.h3 ch on cfih.h3_id = ch.id
            JOIN public.feature pf on pf.full_name = cf.full_name
            JOIN public.h3 ph on ch.hex_index = ph.hex_index
        ON CONFLICT DO NOTHING;

        DELETE FROM csv_tables.h3
        WHERE EXISTS(
            SELECT *
            FROM public.h3
            WHERE csv_tables.h3.hex_index = public.h3.hex_index
        );

        DELETE FROM csv_tables.feature
        WHERE EXISTS(
            SELECT *
            FROM public.feature
            WHERE csv_tables.feature.full_name = public.feature.full_name
        );

        DELETE FROM csv_tables.feature_in_h3
        WHERE EXISTS(
            SELECT *
            FROM public.feature_in_h3
            WHERE csv_tables.feature_in_h3.h3_id IS NOT NULL
        );
    end;
$$;


ALTER PROCEDURE public.insert_from_csv() OWNER TO postgres;

--
-- Name: insert_from_csv(boolean); Type: PROCEDURE; Schema: public; Owner: postgres
--

CREATE PROCEDURE public.insert_from_csv(IN date_like_integer boolean)
    LANGUAGE plpgsql
    AS $$
    BEGIN
        INSERT INTO public.feature (full_name, located_name)
        SELECT
            full_name,
            located_name
        FROM csv_tables.feature
        ON CONFLICT DO NOTHING;

        INSERT INTO public.h3 (hex_index, longitude, latitude, size, region_id)
        SELECT
            hex_index,
            longitude,
            latitude,
            size,
            region_id
        FROM csv_tables.h3
        ON CONFLICT DO NOTHING;

        if date_like_integer then
            INSERT INTO public.feature_in_h3 (feature_id, h3_id, feature_measurement, date_of)
            SELECT
                pf.id,
                ph.id,
                cfih.feature_measurement,
                make_timestamp(cfih.year_of, 1, 1, 1, 1, 1)
            FROM csv_tables.feature_in_h3 cfih
                JOIN csv_tables.feature cf on cfih.feature_id = cf.id
                JOIN csv_tables.h3 ch on cfih.h3_id = ch.id
                JOIN public.feature pf on pf.full_name = cf.full_name
                JOIN public.h3 ph on ch.hex_index = ph.hex_index
            ON CONFLICT DO NOTHING;
        else
            INSERT INTO public.feature_in_h3 (feature_id, h3_id, feature_measurement, date_of)
            SELECT
                pf.id,
                ph.id,
                cfih.feature_measurement,
                cfih.date_of
            FROM csv_tables.feature_in_h3 cfih
                JOIN csv_tables.feature cf on cfih.feature_id = cf.id
                JOIN csv_tables.h3 ch on cfih.h3_id = ch.id
                JOIN public.feature pf on pf.full_name = cf.full_name
                JOIN public.h3 ph on ch.hex_index = ph.hex_index
            ON CONFLICT DO NOTHING;
        end if;

        DELETE FROM csv_tables.h3
        WHERE EXISTS(
            SELECT *
            FROM public.h3
            WHERE csv_tables.h3.hex_index = public.h3.hex_index
        );

        DELETE FROM csv_tables.feature
        WHERE EXISTS(
            SELECT *
            FROM public.feature
            WHERE csv_tables.feature.full_name = public.feature.full_name
        );

        DELETE FROM csv_tables.feature_in_h3
        WHERE EXISTS(
            SELECT *
            FROM public.feature_in_h3
            WHERE csv_tables.feature_in_h3.h3_id IS NOT NULL
        );
    end;
$$;


ALTER PROCEDURE public.insert_from_csv(IN date_like_integer boolean) OWNER TO postgres;

--
-- Name: set_updated_at(); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION public.set_updated_at() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
  BEGIN
    new.updated_at = now();
    RETURN new;
  END;
$$;


ALTER FUNCTION public.set_updated_at() OWNER TO postgres;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: feature; Type: TABLE; Schema: csv_tables; Owner: postgres
--

CREATE TABLE csv_tables.feature (
    id bigint,
    full_name character varying(200),
    located_name character varying(200)
);


ALTER TABLE csv_tables.feature OWNER TO postgres;

--
-- Name: feature_in_h3; Type: TABLE; Schema: csv_tables; Owner: postgres
--

CREATE TABLE csv_tables.feature_in_h3 (
    feature_id bigint,
    h3_id bigint,
    date_of timestamp with time zone,
    feature_measurement double precision,
    year_of integer
);


ALTER TABLE csv_tables.feature_in_h3 OWNER TO postgres;

--
-- Name: h3; Type: TABLE; Schema: csv_tables; Owner: postgres
--

CREATE TABLE csv_tables.h3 (
    id bigint,
    hex_index character varying(16),
    longitude double precision,
    latitude double precision,
    size integer,
    region_id bigint
);


ALTER TABLE csv_tables.h3 OWNER TO postgres;

--
-- Name: administrative_unit; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.administrative_unit (
    id bigint NOT NULL,
    boundary public.geometry,
    is_predefined boolean DEFAULT false,
    located_names jsonb,
    center public.geometry(Point,4326)
);


ALTER TABLE public.administrative_unit OWNER TO postgres;

--
-- Name: app_user; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.app_user (
    id bigint NOT NULL,
    email character varying(254) NOT NULL,
    username character varying(30) NOT NULL,
    password_hash character varying(60) NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    role character varying(20) DEFAULT 'user'::character varying NOT NULL,
    full_name character varying(200),
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.app_user OWNER TO postgres;

--
-- Name: available_product_for_user; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.available_product_for_user (
    user_id bigint NOT NULL,
    product_id bigint NOT NULL,
    valid_from timestamp without time zone,
    valid_until timestamp without time zone,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.available_product_for_user OWNER TO postgres;

--
-- Name: cheque; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.cheque (
    reason bigint NOT NULL,
    bank_order_id character varying(36),
    received_at timestamp without time zone DEFAULT now(),
    status character varying(10),
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    CONSTRAINT cheque_status_check CHECK (((status)::text = ANY (ARRAY[('WAITING'::character varying)::text, ('PAID'::character varying)::text, ('REJECTED'::character varying)::text])))
);


ALTER TABLE public.cheque OWNER TO postgres;

--
-- Name: cheque_reason_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.cheque_reason_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.cheque_reason_seq OWNER TO postgres;

--
-- Name: cheque_reason_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.cheque_reason_seq OWNED BY public.cheque.reason;


--
-- Name: document_of_operation; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.document_of_operation (
    id bigint NOT NULL,
    reason bigint,
    client_id bigint,
    operation_type character varying(8),
    created_at timestamp without time zone DEFAULT now(),
    updated_at timestamp without time zone DEFAULT now(),
    CONSTRAINT document_of_operation_operation_type_check CHECK (((operation_type)::text = ANY (ARRAY[('REFUSAL'::character varying)::text, ('PURCHASE'::character varying)::text])))
);


ALTER TABLE public.document_of_operation OWNER TO postgres;

--
-- Name: document_of_operation_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.document_of_operation_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.document_of_operation_id_seq OWNER TO postgres;

--
-- Name: document_of_operation_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.document_of_operation_id_seq OWNED BY public.document_of_operation.id;


--
-- Name: metric; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.metric (
    id bigint NOT NULL,
    code character varying(200),
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    aggregation_type character varying(32) DEFAULT 'SUM'::character varying,
    located_names jsonb
);


ALTER TABLE public.metric OWNER TO postgres;

--
-- Name: feature_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.feature_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.feature_id_seq OWNER TO postgres;

--
-- Name: feature_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.feature_id_seq OWNED BY public.metric.id;


--
-- Name: metric_category; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.metric_category (
    id bigint NOT NULL,
    located_names jsonb,
    parent bigint
);


ALTER TABLE public.metric_category OWNER TO postgres;

--
-- Name: feature_layer_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.feature_layer_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.feature_layer_id_seq OWNER TO postgres;

--
-- Name: feature_layer_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.feature_layer_id_seq OWNED BY public.metric_category.id;


--
-- Name: feature_value_on_object; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.feature_value_on_object (
    feature_id bigint NOT NULL,
    map_object_id bigint NOT NULL,
    feature_measurement double precision,
    date_of timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.feature_value_on_object OWNER TO postgres;

--
-- Name: flyway_schema_history; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.flyway_schema_history (
    installed_rank integer NOT NULL,
    version character varying(50),
    description character varying(200) NOT NULL,
    type character varying(20) NOT NULL,
    script character varying(1000) NOT NULL,
    checksum integer,
    installed_by character varying(100) NOT NULL,
    installed_on timestamp without time zone DEFAULT now() NOT NULL,
    execution_time integer NOT NULL,
    success boolean NOT NULL
);


ALTER TABLE public.flyway_schema_history OWNER TO postgres;

--
-- Name: geo_place; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.geo_place (
    id bigint NOT NULL,
    h3_id bigint NOT NULL,
    longitude double precision,
    latitude double precision,
    identity_number character varying(12),
    full_name character varying(200),
    extra_data jsonb,
    CONSTRAINT geo_place_latitude_check CHECK (((latitude >= ('-90'::integer)::double precision) AND (latitude <= (90)::double precision))),
    CONSTRAINT geo_place_longitude_check CHECK (((longitude >= ('-180'::integer)::double precision) AND (longitude <= (180)::double precision)))
);


ALTER TABLE public.geo_place OWNER TO postgres;

--
-- Name: geo_place_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.geo_place_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.geo_place_id_seq OWNER TO postgres;

--
-- Name: geo_place_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.geo_place_id_seq OWNED BY public.geo_place.id;


--
-- Name: geo_region_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.geo_region_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.geo_region_id_seq OWNER TO postgres;

--
-- Name: geo_region_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.geo_region_id_seq OWNED BY public.administrative_unit.id;


--
-- Name: h3; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.h3 (
    id bigint NOT NULL,
    hex character varying(16),
    center_lon double precision,
    center_lat double precision,
    size smallint,
    object_id bigint
);


ALTER TABLE public.h3 OWNER TO postgres;

--
-- Name: plot; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.plot (
    id bigint NOT NULL,
    boundary public.geometry,
    created_at timestamp with time zone DEFAULT now(),
    updated_at timestamp with time zone DEFAULT now(),
    size smallint,
    center public.geometry(Point,4326)
);


ALTER TABLE public.plot OWNER TO postgres;

--
-- Name: h3_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.h3_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.h3_id_seq OWNER TO postgres;

--
-- Name: h3_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.h3_id_seq OWNED BY public.plot.id;


--
-- Name: h3_id_seq1; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.h3_id_seq1
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.h3_id_seq1 OWNER TO postgres;

--
-- Name: h3_id_seq1; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.h3_id_seq1 OWNED BY public.h3.id;


--
-- Name: legal_document; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.legal_document (
    id bigint NOT NULL,
    full_name character varying(50) NOT NULL,
    text bytea
);


ALTER TABLE public.legal_document OWNER TO postgres;

--
-- Name: legal_document_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.legal_document_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.legal_document_id_seq OWNER TO postgres;

--
-- Name: legal_document_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.legal_document_id_seq OWNED BY public.legal_document.id;


--
-- Name: map_object_of_region; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.map_object_of_region (
    object_on_map_id bigint,
    geo_region_id bigint,
    created_at timestamp with time zone DEFAULT now(),
    updated_at timestamp with time zone DEFAULT now()
);


ALTER TABLE public.map_object_of_region OWNER TO postgres;

--
-- Name: metric_category_content; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.metric_category_content (
    category_id bigint NOT NULL,
    metric_id bigint NOT NULL
);


ALTER TABLE public.metric_category_content OWNER TO postgres;

--
-- Name: product; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.product (
    id bigint NOT NULL,
    region bigint NOT NULL,
    created_at timestamp with time zone,
    updated_at timestamp with time zone,
    is_predefined boolean DEFAULT false,
    located_names jsonb,
    descriptions jsonb,
    category bigint
);


ALTER TABLE public.product OWNER TO postgres;

--
-- Name: product_category; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.product_category (
    id bigint NOT NULL,
    parent bigint,
    located_names jsonb
);


ALTER TABLE public.product_category OWNER TO postgres;

--
-- Name: product_category_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.product_category_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.product_category_id_seq OWNER TO postgres;

--
-- Name: product_category_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.product_category_id_seq OWNED BY public.product_category.id;


--
-- Name: product_content; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.product_content (
    category_id bigint NOT NULL,
    product_id bigint NOT NULL
);


ALTER TABLE public.product_content OWNER TO postgres;

--
-- Name: product_discount; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.product_discount (
    id bigint NOT NULL,
    product_id bigint NOT NULL,
    discount_type character varying(20) NOT NULL,
    amount double precision NOT NULL,
    valid_from timestamp with time zone,
    valid_until timestamp with time zone,
    is_active boolean DEFAULT true,
    created_at timestamp without time zone DEFAULT now(),
    updated_at timestamp without time zone DEFAULT now(),
    CONSTRAINT product_discount_amount_check CHECK ((amount >= (0)::double precision)),
    CONSTRAINT product_discount_discount_type_check CHECK (((discount_type)::text = ANY (ARRAY[('PERCENT'::character varying)::text, ('FIXED'::character varying)::text])))
);


ALTER TABLE public.product_discount OWNER TO postgres;

--
-- Name: product_discount_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.product_discount_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.product_discount_id_seq OWNER TO postgres;

--
-- Name: product_discount_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.product_discount_id_seq OWNED BY public.product_discount.id;


--
-- Name: product_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.product_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.product_id_seq OWNER TO postgres;

--
-- Name: product_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.product_id_seq OWNED BY public.product.id;


--
-- Name: product_of_operation; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.product_of_operation (
    operation_id bigint NOT NULL,
    product_id bigint NOT NULL,
    days_for_subscription smallint,
    start_price double precision,
    provided_discount bigint
);


ALTER TABLE public.product_of_operation OWNER TO postgres;

--
-- Name: products_accumulation_register; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.products_accumulation_register (
    registrator bigint NOT NULL,
    user_id bigint NOT NULL,
    product_id bigint NOT NULL,
    operation_type character varying(8),
    created_at timestamp without time zone,
    valid_from timestamp without time zone,
    valid_until timestamp without time zone,
    CONSTRAINT products_accumulation_register_operation_type_check CHECK (((operation_type)::text = ANY (ARRAY[('REFUSAL'::character varying)::text, ('PURCHASE'::character varying)::text])))
);


ALTER TABLE public.products_accumulation_register OWNER TO postgres;

--
-- Name: purchase; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.purchase (
    id bigint NOT NULL,
    user_id bigint NOT NULL,
    product_id bigint NOT NULL,
    date_of timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.purchase OWNER TO postgres;

--
-- Name: purchase_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.purchase_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.purchase_id_seq OWNER TO postgres;

--
-- Name: purchase_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.purchase_id_seq OWNED BY public.purchase.id;


--
-- Name: shopping_cart_item; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.shopping_cart_item (
    user_id bigint NOT NULL,
    product_id bigint NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.shopping_cart_item OWNER TO postgres;

--
-- Name: website_user_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.website_user_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.website_user_id_seq OWNER TO postgres;

--
-- Name: website_user_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.website_user_id_seq OWNED BY public.app_user.id;


--
-- Name: administrative_unit id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.administrative_unit ALTER COLUMN id SET DEFAULT nextval('public.geo_region_id_seq'::regclass);


--
-- Name: app_user id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.app_user ALTER COLUMN id SET DEFAULT nextval('public.website_user_id_seq'::regclass);


--
-- Name: cheque reason; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cheque ALTER COLUMN reason SET DEFAULT nextval('public.cheque_reason_seq'::regclass);


--
-- Name: document_of_operation id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.document_of_operation ALTER COLUMN id SET DEFAULT nextval('public.document_of_operation_id_seq'::regclass);


--
-- Name: geo_place id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.geo_place ALTER COLUMN id SET DEFAULT nextval('public.geo_place_id_seq'::regclass);


--
-- Name: h3 id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.h3 ALTER COLUMN id SET DEFAULT nextval('public.h3_id_seq1'::regclass);


--
-- Name: legal_document id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.legal_document ALTER COLUMN id SET DEFAULT nextval('public.legal_document_id_seq'::regclass);


--
-- Name: metric id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric ALTER COLUMN id SET DEFAULT nextval('public.feature_id_seq'::regclass);


--
-- Name: metric_category id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric_category ALTER COLUMN id SET DEFAULT nextval('public.feature_layer_id_seq'::regclass);


--
-- Name: plot id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.plot ALTER COLUMN id SET DEFAULT nextval('public.h3_id_seq'::regclass);


--
-- Name: product id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product ALTER COLUMN id SET DEFAULT nextval('public.product_id_seq'::regclass);


--
-- Name: product_category id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_category ALTER COLUMN id SET DEFAULT nextval('public.product_category_id_seq'::regclass);


--
-- Name: product_discount id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_discount ALTER COLUMN id SET DEFAULT nextval('public.product_discount_id_seq'::regclass);


--
-- Name: purchase id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.purchase ALTER COLUMN id SET DEFAULT nextval('public.purchase_id_seq'::regclass);


--
-- Name: available_product_for_user available_product_for_user_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.available_product_for_user
    ADD CONSTRAINT available_product_for_user_pkey PRIMARY KEY (user_id, product_id);


--
-- Name: cheque cheque_bank_order_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cheque
    ADD CONSTRAINT cheque_bank_order_id_key UNIQUE (bank_order_id);


--
-- Name: cheque cheque_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cheque
    ADD CONSTRAINT cheque_pkey PRIMARY KEY (reason);


--
-- Name: document_of_operation document_of_operation_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.document_of_operation
    ADD CONSTRAINT document_of_operation_pkey PRIMARY KEY (id);


--
-- Name: metric feature_full_name_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric
    ADD CONSTRAINT feature_full_name_key UNIQUE (code);


--
-- Name: feature_value_on_object feature_in_h3_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.feature_value_on_object
    ADD CONSTRAINT feature_in_h3_pkey PRIMARY KEY (feature_id, map_object_id, date_of);


--
-- Name: metric_category_content feature_in_layer_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric_category_content
    ADD CONSTRAINT feature_in_layer_pkey PRIMARY KEY (category_id, metric_id);


--
-- Name: metric_category feature_layer_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric_category
    ADD CONSTRAINT feature_layer_pkey PRIMARY KEY (id);


--
-- Name: metric feature_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric
    ADD CONSTRAINT feature_pkey PRIMARY KEY (id);


--
-- Name: flyway_schema_history flyway_schema_history_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.flyway_schema_history
    ADD CONSTRAINT flyway_schema_history_pk PRIMARY KEY (installed_rank);


--
-- Name: geo_place geo_place_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.geo_place
    ADD CONSTRAINT geo_place_pkey PRIMARY KEY (id);


--
-- Name: administrative_unit geo_region_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.administrative_unit
    ADD CONSTRAINT geo_region_pkey PRIMARY KEY (id);


--
-- Name: h3 h3_hex_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.h3
    ADD CONSTRAINT h3_hex_key UNIQUE (hex);


--
-- Name: plot h3_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.plot
    ADD CONSTRAINT h3_pkey PRIMARY KEY (id);


--
-- Name: h3 h3_pkey1; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.h3
    ADD CONSTRAINT h3_pkey1 PRIMARY KEY (id);


--
-- Name: product_content layer_in_product_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_content
    ADD CONSTRAINT layer_in_product_pkey PRIMARY KEY (category_id, product_id);


--
-- Name: legal_document legal_document_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.legal_document
    ADD CONSTRAINT legal_document_pkey PRIMARY KEY (id);


--
-- Name: product_category product_category_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_category
    ADD CONSTRAINT product_category_pkey PRIMARY KEY (id);


--
-- Name: product_discount product_discount_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_discount
    ADD CONSTRAINT product_discount_pkey PRIMARY KEY (id);


--
-- Name: product_of_operation product_of_operation_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_of_operation
    ADD CONSTRAINT product_of_operation_pkey PRIMARY KEY (operation_id, product_id);


--
-- Name: product product_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT product_pkey PRIMARY KEY (id);


--
-- Name: products_accumulation_register products_accumulation_register_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products_accumulation_register
    ADD CONSTRAINT products_accumulation_register_pkey PRIMARY KEY (registrator, user_id, product_id);


--
-- Name: purchase purchase_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.purchase
    ADD CONSTRAINT purchase_pkey PRIMARY KEY (id);


--
-- Name: shopping_cart_item shopping_cart_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.shopping_cart_item
    ADD CONSTRAINT shopping_cart_pkey PRIMARY KEY (user_id, product_id);


--
-- Name: app_user website_user_email_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.app_user
    ADD CONSTRAINT website_user_email_key UNIQUE (email);


--
-- Name: app_user website_user_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.app_user
    ADD CONSTRAINT website_user_pkey PRIMARY KEY (id);


--
-- Name: app_user website_user_username_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.app_user
    ADD CONSTRAINT website_user_username_key UNIQUE (username);


--
-- Name: flyway_schema_history_s_idx; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX flyway_schema_history_s_idx ON public.flyway_schema_history USING btree (success);


--
-- Name: idx_administrative_unit_boundary; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_administrative_unit_boundary ON public.administrative_unit USING gist (boundary);


--
-- Name: idx_administrative_unit_center; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_administrative_unit_center ON public.administrative_unit USING gist (center);


--
-- Name: idx_extra_data_gin; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_extra_data_gin ON public.geo_place USING gin (extra_data);


--
-- Name: idx_feature_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_feature_id ON public.feature_value_on_object USING btree (feature_id);


--
-- Name: idx_feature_in_layer_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_feature_in_layer_id ON public.metric_category_content USING btree (metric_id);


--
-- Name: idx_h3_hex; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_h3_hex ON public.h3 USING btree (hex);


--
-- Name: idx_h3_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_h3_id ON public.geo_place USING btree (h3_id);


--
-- Name: idx_h3_id_feature; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_h3_id_feature ON public.feature_value_on_object USING btree (map_object_id);


--
-- Name: idx_h3_identity_number; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_h3_identity_number ON public.geo_place USING btree (h3_id, identity_number);


--
-- Name: idx_h3_object_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_h3_object_id ON public.h3 USING btree (object_id);


--
-- Name: idx_h3_size; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_h3_size ON public.h3 USING btree (size);


--
-- Name: idx_layer_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_layer_id ON public.product_content USING btree (category_id);


--
-- Name: idx_product_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_product_id ON public.purchase USING btree (product_id);


--
-- Name: idx_user_id; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_user_id ON public.purchase USING btree (user_id);


--
-- Name: idx_user_product; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_user_product ON public.purchase USING btree (user_id, product_id);


--
-- Name: map_object_of_region on_update_map_object_of_region_change_updated_at; Type: TRIGGER; Schema: public; Owner: postgres
--

CREATE TRIGGER on_update_map_object_of_region_change_updated_at BEFORE UPDATE ON public.map_object_of_region FOR EACH ROW EXECUTE FUNCTION public.set_updated_at();


--
-- Name: plot on_updating_object_on_map_change_updated_at; Type: TRIGGER; Schema: public; Owner: postgres
--

CREATE TRIGGER on_updating_object_on_map_change_updated_at BEFORE UPDATE ON public.plot FOR EACH ROW EXECUTE FUNCTION public.set_updated_at();


--
-- Name: available_product_for_user available_product_for_user_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.available_product_for_user
    ADD CONSTRAINT available_product_for_user_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id);


--
-- Name: available_product_for_user available_product_for_user_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.available_product_for_user
    ADD CONSTRAINT available_product_for_user_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.app_user(id);


--
-- Name: cheque cheque_reason_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cheque
    ADD CONSTRAINT cheque_reason_fkey FOREIGN KEY (reason) REFERENCES public.document_of_operation(id);


--
-- Name: document_of_operation document_of_operation_client_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.document_of_operation
    ADD CONSTRAINT document_of_operation_client_id_fkey FOREIGN KEY (client_id) REFERENCES public.app_user(id);


--
-- Name: document_of_operation document_of_operation_reason_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.document_of_operation
    ADD CONSTRAINT document_of_operation_reason_fkey FOREIGN KEY (reason) REFERENCES public.document_of_operation(id);


--
-- Name: feature_value_on_object feature_in_h3_feature_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.feature_value_on_object
    ADD CONSTRAINT feature_in_h3_feature_id_fkey FOREIGN KEY (feature_id) REFERENCES public.metric(id);


--
-- Name: feature_value_on_object feature_in_h3_h3_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.feature_value_on_object
    ADD CONSTRAINT feature_in_h3_h3_id_fkey FOREIGN KEY (map_object_id) REFERENCES public.plot(id);


--
-- Name: metric_category_content feature_in_layer_feature_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric_category_content
    ADD CONSTRAINT feature_in_layer_feature_id_fkey FOREIGN KEY (metric_id) REFERENCES public.metric(id);


--
-- Name: metric_category_content feature_in_layer_layer_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric_category_content
    ADD CONSTRAINT feature_in_layer_layer_id_fkey FOREIGN KEY (category_id) REFERENCES public.metric_category(id);


--
-- Name: geo_place geo_place_h3_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.geo_place
    ADD CONSTRAINT geo_place_h3_id_fkey FOREIGN KEY (h3_id) REFERENCES public.plot(id);


--
-- Name: h3 h3_object_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.h3
    ADD CONSTRAINT h3_object_id_fkey FOREIGN KEY (object_id) REFERENCES public.plot(id);


--
-- Name: product_content layer_in_product_layer_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_content
    ADD CONSTRAINT layer_in_product_layer_id_fkey FOREIGN KEY (category_id) REFERENCES public.metric_category(id);


--
-- Name: product_content layer_in_product_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_content
    ADD CONSTRAINT layer_in_product_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id);


--
-- Name: map_object_of_region map_object_of_region__to__geo_region__fk; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.map_object_of_region
    ADD CONSTRAINT map_object_of_region__to__geo_region__fk FOREIGN KEY (geo_region_id) REFERENCES public.administrative_unit(id);


--
-- Name: map_object_of_region map_object_of_region__to__object_on_map__fk; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.map_object_of_region
    ADD CONSTRAINT map_object_of_region__to__object_on_map__fk FOREIGN KEY (object_on_map_id) REFERENCES public.plot(id);


--
-- Name: metric_category metric_category_parent_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.metric_category
    ADD CONSTRAINT metric_category_parent_fkey FOREIGN KEY (parent) REFERENCES public.metric_category(id);


--
-- Name: product product_category_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT product_category_id_fkey FOREIGN KEY (category) REFERENCES public.product_category(id);


--
-- Name: product_category product_category_parent_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_category
    ADD CONSTRAINT product_category_parent_fkey FOREIGN KEY (parent) REFERENCES public.product_category(id);


--
-- Name: product_discount product_discount_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_discount
    ADD CONSTRAINT product_discount_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id) ON DELETE CASCADE;


--
-- Name: product_of_operation product_of_operation_operation_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_of_operation
    ADD CONSTRAINT product_of_operation_operation_id_fkey FOREIGN KEY (operation_id) REFERENCES public.document_of_operation(id);


--
-- Name: product_of_operation product_of_operation_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_of_operation
    ADD CONSTRAINT product_of_operation_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id);


--
-- Name: product_of_operation product_of_operation_provided_discount_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product_of_operation
    ADD CONSTRAINT product_of_operation_provided_discount_fkey FOREIGN KEY (provided_discount) REFERENCES public.product_discount(id);


--
-- Name: product product_region_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT product_region_fkey FOREIGN KEY (region) REFERENCES public.administrative_unit(id);


--
-- Name: products_accumulation_register products_accumulation_register_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products_accumulation_register
    ADD CONSTRAINT products_accumulation_register_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id);


--
-- Name: products_accumulation_register products_accumulation_register_registrator_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products_accumulation_register
    ADD CONSTRAINT products_accumulation_register_registrator_fkey FOREIGN KEY (registrator) REFERENCES public.cheque(reason);


--
-- Name: products_accumulation_register products_accumulation_register_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products_accumulation_register
    ADD CONSTRAINT products_accumulation_register_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.app_user(id);


--
-- Name: purchase purchase_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.purchase
    ADD CONSTRAINT purchase_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id);


--
-- Name: purchase purchase_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.purchase
    ADD CONSTRAINT purchase_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.app_user(id);


--
-- Name: shopping_cart_item shopping_cart_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.shopping_cart_item
    ADD CONSTRAINT shopping_cart_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.product(id) ON DELETE CASCADE;


--
-- Name: shopping_cart_item shopping_cart_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.shopping_cart_item
    ADD CONSTRAINT shopping_cart_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.app_user(id) ON DELETE CASCADE;


--
-- PostgreSQL database dump complete
--

\unrestrict 3FAkp52oaGv5NGm37psxjLGc3edBbJs6ebUOBiPluFlugNjEd4zML1U2FkeIweU

